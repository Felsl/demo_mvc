CREATE DATABASE mvc_demo;
USE mvc_demo;

CREATE TABLE Product (
    productID INT PRIMARY KEY AUTO_INCREMENT,
    proName VARCHAR(64),
    oder INT,
    isActive BIT
);

INSERT INTO Product (proName, oder, isActive) VALUES ('Sản phẩm A', 1, 1);
INSERT INTO Product (proName, oder, isActive) VALUES ('Sản phẩm B', 2, 0);
