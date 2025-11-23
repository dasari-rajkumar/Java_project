CREATE DATABASE flightdb;
USE flightdb;
CREATE TABLE flight (
    flightId INT PRIMARY KEY,
    source VARCHAR(50),
    destination VARCHAR(50),
    price DOUBLE
);
