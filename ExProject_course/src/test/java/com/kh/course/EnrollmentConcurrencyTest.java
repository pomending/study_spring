package com.kh.course;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class EnrollmentConcurrencyTest {

    public static String send(int studentId, int courseId)
            throws Exception {

        URL url = new URL("http://localhost:9090/course/enrollment.do");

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
    	
    	Thread t1 = new Thread(new EnrollmentTask(1, 3));
    	Thread t2 = new Thread(new EnrollmentTask(4, 3));

    	t1.start();
    	t2.start();

    }
    
    static class EnrollmentTask implements Runnable {

        private final int studentId;
        private final int courseId;

        public EnrollmentTask(int studentId, int courseId) {
            this.studentId = studentId;
            this.courseId = courseId;
        }

        @Override
        public void run() {
            try {
                String result = send(studentId, courseId);
                System.out.println(studentId + "번 학생 : " + result);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}