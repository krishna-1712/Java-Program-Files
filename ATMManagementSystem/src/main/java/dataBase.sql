CREATE DATABASE Student;
USE Student;

CREATE TABLE std_Details(
                            reg_no INT,
                            std_name VARCHAR(100),
                            std_age INT,
                            std_dept VARCHAR(100)
);

INSERT INTO std_Details
(reg_no ,std_name ,std_age ,std_dept)
VALUES
    (20,'Keerthivasan',22,'IT');
(17,'Krishnakumar',21,'IT'),
(19,'Jagadesh',20,'CSE'),
(11,'Dhineshraji',20,'IT'),
(34,'Rohith',20,'IT');

SELECT * FROM std_Details;
ALTER TABLE std_Details
    ADD city VARCHAR(100);
show tables;

UPDATE std_Details
SET std_name = 'Keerthivasan'
WHERE reg_no=20;



SELECT * FROM std_Details WHERE std_dept = 'IT';


show tables;
delete  from std_Details where reg_no=17

select * From std_details where std_age =21;




