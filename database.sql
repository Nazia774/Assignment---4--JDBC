CREATE DATABASE college;
USE college;

CREATE TABLE Students(
    id INT PRIMARY KEY,
    name VARCHAR(50),
    branch VARCHAR(10),
    semester INT,
    percentage FLOAT,
    year_of_passing INT
);
SHOW DATABASES;
SHOW TABLES;
