insert into teacher values( seq_teacher_id.nextVal, '홍선생' );
insert into teacher values( seq_teacher_id.nextVal, '최선생' );


insert into student (student_id, student_name, login_id, password) values( seq_student_id.nextVal, '김학생', 'student1', '$2a$10$cPhixAddyJucrxmac7b6Eu3meGE/xeqkYBje6hCUs0n2jeJQQTE.q' );
insert into student (student_id, student_name, login_id, password) values( seq_student_id.nextVal, '이학생', 'student2', '$2a$10$.f7vRDSg4nFPJ1HsUcFMCuOvphWxgTTx1N6AkH8LOIa9M881LQSOC' );
insert into student (student_id, student_name, login_id, password) values( seq_student_id.nextVal, '박학생', 'student3', '$2a$10$qT0osKsea9IcJ53GVExiLOqC6h69tkAKs6QLSX34Dpk7G54ZVHO.a' );
insert into student (student_id, student_name, login_id, password) values( seq_student_id.nextVal, '최학생', 'student4', '$2a$10$7hK8hydXSBapvpsmByHeEe.36es9ewJ3KB/l3Z7ax2eTP2rSO7D92' );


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


UPDATE student
SET login_id = 'student1', 
password = '$2a$10$cPhixAddyJucrxmac7b6Eu3meGE/xeqkYBje6hCUs0n2jeJQQTE.q'
WHERE student_id = 1;

UPDATE student
SET login_id = 'student2', 
password = '$2a$10$.f7vRDSg4nFPJ1HsUcFMCuOvphWxgTTx1N6AkH8LOIa9M881LQSOC'
WHERE student_id = 2;

UPDATE student
SET login_id = 'student3', 
password = '$2a$10$qT0osKsea9IcJ53GVExiLOqC6h69tkAKs6QLSX34Dpk7G54ZVHO.a'
WHERE student_id = 3;

UPDATE student
SET login_id = 'student4', 
password = '$2a$10$7hK8hydXSBapvpsmByHeEe.36es9ewJ3KB/l3Z7ax2eTP2rSO7D92'
WHERE student_id = 4;

commit;
















