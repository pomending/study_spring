create sequence seq_teacher_id;
create sequence seq_student_id;
create sequence seq_course_id;

create table teacher(
	teacher_id NUMBER(9) primary key,
	teacher_name VARCHAR2(20) not null
);

create table student(
	student_id NUMBER(9) primary key,
	student_name VARCHAR2(20) not null
);

create table course(
	course_id NUMBER(9) primary key,
	course_name VARCHAR2(50) not null,
	teacher_id NUMBER(9) not null,
	start_date DATE not null,
	end_date DATE not null,
	max_students NUMBER(3) not null,
	present_students NUMBER(3) default 0 not null,
	CONSTRAINT fk_course_teacher
		FOREIGN KEY (teacher_id)
		REFERENCES teacher(teacher_id),
	CONSTRAINT chk_course_students
		CHECK (present_students <= max_students
				and present_students >= 0
				and max_students >= 1) ,
	CONSTRAINT chk_course_date
		CHECK (start_date <= end_date)
);

create table enrollment(
	student_id NUMBER(9) not null,
	course_id NUMBER(9) not null,
	CONSTRAINT fk_enrollment_student
		FOREIGN KEY (student_id)
		REFERENCES student(student_id),
	CONSTRAINT fk_enrollment_course
		FOREIGN KEY (course_id)
		REFERENCES course(course_id),
	CONSTRAINT pk_enrollment 
		PRIMARY KEY (student_id, course_id)
);

create sequence seq_waiting_no;

alter table enrollment ADD(
	status VARCHAR2(10) DEFAULT 'ENROLLED' not null,
	waiting_no NUMBER(9) UNIQUE CHECK ( waiting_no > 0 )
);

alter table enrollment ADD CONSTRAINT
	chk_enrollment_status
		CHECK (
			( status = 'ENROLLED' and waiting_no IS NULL )
			or 
			( status = 'WAITING' and waiting_no IS NOT NULL )
		);
















