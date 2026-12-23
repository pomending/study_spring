package com.kh.course;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.CountDownLatch;

public class EnrollmentConcurrencyTest {

    public static String send(int studentId, int courseId)
            throws Exception {

    	URL url = new URL("http://localhost:9090/course/cancel_enrollment.do");

        HttpURLConnection conn =
                (HttpURLConnection) url.openConnection();

        conn.setRequestMethod("POST");
        conn.setDoOutput(true);
        conn.setConnectTimeout(5000);
        conn.setReadTimeout(10000);
        conn.setRequestProperty("Content-Type",
                "application/x-www-form-urlencoded");

        String param = "studentId=" + studentId
                     + "&courseId=" + courseId;

        OutputStream out = conn.getOutputStream();
        out.write(param.getBytes("UTF-8"));
        out.close();

        BufferedReader br = new BufferedReader(
                new InputStreamReader(conn.getInputStream(), "UTF-8"));

        String result = br.readLine();

        br.close();
        conn.disconnect();

        return result;
    }

    public static void main(String[] args) throws Exception {

        CountDownLatch ready = new CountDownLatch(2);
        CountDownLatch start = new CountDownLatch(1);

        Thread t1 = new Thread(new EnrollmentTask(1, 3, ready, start));
        Thread t2 = new Thread(new EnrollmentTask(1, 3, ready, start));

        t1.start();
        t2.start();

        ready.await();
        start.countDown();

        t1.join();
        t2.join();

        System.out.println("테스트 종료");
    }
    
    static class EnrollmentTask implements Runnable {

        private final int studentId;
        private final int courseId;
        private final CountDownLatch ready;
        private final CountDownLatch start;

        public EnrollmentTask(int studentId, int courseId, CountDownLatch ready, CountDownLatch start) {
            this.studentId = studentId;
            this.courseId = courseId;
            this.ready = ready;
            this.start = start;
        }

        @Override
        public void run() {
            try {
                ready.countDown();
                start.await();

                String result = send(studentId, courseId);
                System.out.println(studentId + "번 학생 : " + result);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}