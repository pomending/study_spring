insert into teacher values( seq_teacher_id.nextVal, '홍선생' );
insert into teacher values( seq_teacher_id.nextVal, '최선생' );


insert into student values( seq_student_id.nextVal, '김학생' );
insert into student values( seq_student_id.nextVal, '이학생' );
insert into student values( seq_student_id.nextVal, '박학생' );
insert into student values( seq_student_id.nextVal, '최학생' );


insert into course( course_id, course_name, teacher_id, start_date, end_date, max_students ) values( seq_course_id.nextVal, '수업1', 1, DATE '2026-12-01', DATE '2026-12-16', 5 );
insert into course( course_id, course_name, teacher_id, start_date, end_date, max_students ) values( seq_course_id.nextVal, '수업2', 2, DATE '2026-12-16', DATE '2027-01-01', 1 );
insert into course( course_id, course_name, teacher_id, start_date, end_date, max_students ) values( seq_course_id.nextVal, '수업3', 1, DATE '2026-12-20', DATE '2027-01-01', 3 );
insert into course( course_id, course_name, teacher_id, start_date, end_date, max_students ) values( seq_course_id.nextVal, '수업4', 2, DATE '2026-12-01', DATE '2026-12-18', 2 );


insert into enrollment values( 1, 1 );

insert into enrollment values( 1, 2 );

insert into enrollment values( 1, 3 );

insert into enrollment values( 2, 3 );

insert into enrollment values( 3, 1 );

update course c set present_students = (
	select count(*) from enrollment e where c.course_id = e.course_id
);

commit;


SELECT c.course_id,
       c.course_name,
       c.present_students,
       COUNT(e.student_id) AS actual_students,
       c.max_students
FROM course c
LEFT JOIN enrollment e
    ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name,
         c.present_students, c.max_students
ORDER BY c.course_id;



















