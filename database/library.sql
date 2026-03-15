
CREATE DATABASE librarydb;

USE librarydb;

CREATE TABLE book(
id INT AUTO_INCREMENT PRIMARY KEY,
title VARCHAR(100),
author VARCHAR(100),
category VARCHAR(100),
quantity INT
);

CREATE TABLE users(
id INT AUTO_INCREMENT PRIMARY KEY,
name VARCHAR(100),
email VARCHAR(100),
role VARCHAR(50)
);

CREATE TABLE issue_book(
id INT AUTO_INCREMENT PRIMARY KEY,
book_id INT,
user_id INT,
issue_date DATE,
return_date DATE,
fine DOUBLE
);
