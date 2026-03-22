CREATE TABLE students(
    student_id SERIAL PRIMARY KEY ,
    student_name VARCHAR(100),
    email VARCHAR(100),
    phone_number VARCHAR(100)
);

CREATE TABLE instructors(
    instructor_id SERIAL PRIMARY KEY ,
    instructor_name VARCHAR(150),
    email VARCHAR(100)
);


CREATE TABLE courses
(
    course_id SERIAL PRIMARY KEY ,
    course_name VARCHAR(100),
    description VARCHAR(100),
    instructor_id INT NOT NULL
);

CREATE TABLE student_course(
                            student_id INT NOT NULL ,
                            course_id INT NOT NULL,
                           CONSTRAINT fk_student FOREIGN KEY (student_id) REFERENCES students(student_id),
                           CONSTRAINT fk_course FOREIGN KEY (course_id) REFERENCES courses(course_id)
);