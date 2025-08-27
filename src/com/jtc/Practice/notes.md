 
 
 कैसे चेक करें कि procedure बना या नहीं:

SHOW PROCEDURE STATUS WHERE Db = 'your_database_name';
या सिर्फ देखना है तो:

SHOW CREATE PROCEDURE insertEmployees4;
create table employees4(
  eid int primary key,
  ename varchar (20)
);


DELIMITER $$
create PROCEDURE insertEmployees4(
  IN e_id int,
  IN e_name varchar(20)
)
BEGIN 
   INSERT INTO employees4 (eid ,ename) VALUES (e_id,e_name);
END $$

DELIMITER;

   
 
create PROCEDURE getShow()
BEGIN
  select *from employees4;
END $$

DELIMITER;      