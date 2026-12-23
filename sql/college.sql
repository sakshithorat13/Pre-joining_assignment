CREATE DATABASE CollegeDB;

USE CollegeDB;
CREATE TABLE Departments (
    DeptID INT PRIMARY KEY,
    DeptName VARCHAR(50) NOT NULL UNIQUE,
    HOD VARCHAR(100),
    DeptEmail VARCHAR(100)
);
CREATE TABLE Courses (
    CourseID INT PRIMARY KEY,
    CourseName VARCHAR(100) NOT NULL,
    Duration VARCHAR(30),
    Fees DECIMAL(10,2)
);
CREATE TABLE Students (
    StudentID INT PRIMARY Key,
    FirstName VARCHAR(50) not null,
    LastName VARCHAR(50),
    Email VARCHAR(100) Unique,
    Phone VARCHAR(15),
    Gender VARCHAR(10),
    City VARCHAR(50),

    DeptID INT,
    CourseID INT,

    Marks INT CHECK (Marks BETWEEN 0 and 100),

    FOREIGN KEY (DeptID)
    REFERENCES Departments(DeptID),

    FOREIGN KEY (CourseID)
    REFERENCES Courses(CourseID)
);

insert into departments(DeptID, DeptName, HOD,DeptEmail)
values 
(1, 'Computer Engineering','Mrs.rohini', 'cmpn@college.edu'),
(2, 'Information Technology', 'Mrs.vidya', 'it@college.edu'),
(3, 'Electronics Engineering', 'Mr.Joshi', 'extc@college.edu');

insert into courses
(CourseID,CourseName, Duration, Fees)
values
(101,'Web Develeopment','6 Months', 15000.00),
(102, 'Data Science','8 Months', 20000.00),
(103,'AWS' , '5 Months', 18000.00);

insert into students values (1, 'Sakshi','Thorat' ,'sakshi@gmail.com'
,'9876543210','Female','Kalyan',1,101,92),
(2, 'Riya', 'Sharma', 'riya@gmail.com', '9876543211','Female', 'Mumbai', 2, 102, 85),
(3, 'Aarav', 'Patel','aarav@gmail.com', '9876543212','Male', 'Thane', 1, 103, 76),
(4, 'Neha', 'Desai',
 'neha@gmail.com', '9876543213',
 'Female', 'Dombivli', 3, 101, 89),
(5, 'Om', 'Kulkarni',
 'om@gmail.com', '9876543214',
 'Male', 'Kalyan', 2, 102, 65),
(6, 'Ananya', 'Mehta','ananya@gmail.com', '9876543215','Female', 'Mumbai', 1, 101, 95);

SELECT * FROM Students;

SELECT * FROM Departments;

SELECT * FROM Courses;


