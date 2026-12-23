--distinct
Select distinct DeptID from Students;
--where
select * from Students where marks>90;
--and
select * from Students where DeptID = 1 and Marks >80;
--OR
select * from Students where CIty = 'Kalyan' OR City = 'Mumbai';
--Order By
Select FirstName, Marks from Students order by Marks desc;
--update
Update Students SET Marks = 96 where StudentID = 1;
--delete
Delete from Students where StudentID = 5;

--top
select * from Students LIMIT 3;

--Like
Select * from Students where FirstName like 'A%';

--wildcards
Select * from Students where FirstName like '%a%';

--in
select * from Students where DeptID in (1,3);

--Bertween
select * from Students where Marks between 80 and 90;
 -- rename
 select FirstName as Name, Marks as TotalMarks from Students;

 --inner join
 Select Students.FirstName, Departments.DeptName from Students inner join Departments on Students.DeptID = Departments.DeptID;

 --left join
 select Students.FirstName , Departments.DeptName from Students LEFT join Departments on Students.DeptID = Departments.DeptID;

--right join
 select Students.FirstName , Departments.DeptName from Students right join Departments on Students.DeptID = Departments.DeptID;

--full outer join
 select Students.FirstName , Departments.DeptName from Students full outer join Departments on Students.DeptID = Departments.DeptID;


--union
select FirstName from Students where DeptID = 1
union
select FirstName from Students where DeptID = 2;

--union all 
select FirstName from Students where DeptID = 1
union ALL
select FirstName from Students where DeptID = 2;

--CONSTRAINTS
--default

Alter table Students MODIFY City varchar(50) default 'Mumbai';

--check
Alter table Students ADD CONSTRAINT chk_city CHECK (City IN ('Mumbai', 'Kalyan', 'Pune'));

--unique
Alter table Students ADD CONSTRAINT unique_email UNIQUE (Email);

--Auto Increment
Alter table Students MODIFY StudentID int AUTO_INCREMENT;

--Views
CREATE VIEW HighScores AS SELECT FirstName, Marks ,Email from Students where Marks > 85;
 drop VIEW HighScores;

--not null
select * from Students where phone is not null;

--group by
Select DeptID, COUNT(*) as TotalStudents from Students group by DeptID;

select DeptID COUNT(*) as TotalStudents from Students group by DeptID Having count(*) > 2;

--Aggregate Functions
Select Count(*) as TotalStudents from Students;
Select Sum(Marks) as TotalMarks from Students;
Select Avg(Marks) as AverageMarks from Students;
Select Max(Marks) as HighestMarks from Students;
Select Min(Marks) as LowestMarks from Students;


--STORED PROCEDURES
DELIMITER //

CREATE PROCEDURE GetAllStudents()
BEGIN 
    SELECT * FROM Students;
END //

DELIMITER;
 CALL GetAllStudents(80);

 --prepared statement
 String query = "SELECT * FROM Students WHERE StudentID = ?";

PreparedStatement ps = con.prepareStatement(query);
ps.setInt(1, 1);
ResultSet rs = ps.executeQuery();
while (rs.next()) {
    System.out.println(rs.getString("FirstName"));
}

--callable statement
CallableStatement cs =con.prepareCall("{CALL GetAllStudents()}");

ResultSet rs = cs.executeQuery();
while (rs.next()) {
    System.out.println(rs.getString("FirstName"));
}