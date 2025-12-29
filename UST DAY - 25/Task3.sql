CREATE TABLE Students (
    student_id INT PRIMARY KEY,           
    first_name VARCHAR(30) NOT NULL,      
    last_name VARCHAR(30) NOT NULL,       
    date_of_birth DATE NOT NULL           
);

create table Courses(
course_id int primary key,
course_name varchar(100)
);

alter table Students 
    add column email varchar(255);

ALTER TABLE Courses
        ADD COLUMN instructor_name VARCHAR(50);

desc Students;

