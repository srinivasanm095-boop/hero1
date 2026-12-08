create database training_institute_db;
use training_institute_db;

create table students(
student_id int primary key auto_increment,
student_name varchar(100),
email varchar(100) unique,
phone varchar(15),
department varchar(50)
);

create table courses(
course_id int primary key auto_increment,
course_name varchar(100),
course_fee decimal(10,2),
duration int
);

create table enrollments(
enrollment_id int primary key auto_increment,
student_id int,
course_id int,
amount_paid decimal(10,2),
enrollment_status varchar(30),
foreign key(student_id) references students(student_id),
foreign key(course_id) references courses(course_id)
);
