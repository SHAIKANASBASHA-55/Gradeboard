-- database/schema.sql
CREATE DATABASE IF NOT EXISTS gradeboard;
USE gradeboard;

CREATE TABLE mark_record (
    id            BIGINT AUTO_INCREMENT PRIMARY KEY,
    student_id    VARCHAR(50)  NOT NULL,
    student_name  VARCHAR(100) NOT NULL,
    subject       VARCHAR(100) NOT NULL,
    marks         INT NULL          -- NULL = absent, exactly like your MarkRecord
);

-- seed data (same as your Main.java sample)
INSERT INTO mark_record (student_id, student_name, subject, marks) VALUES
('S1','Alice','Maths',90), ('S1','Alice','Science',85), ('S1','Alice','English',78),
('S2','Bob','Maths',90),   ('S2','Bob','Science',NULL), ('S2','Bob','English',88),
('S3','Charlie','Maths',65), ('S3','Charlie','Science',92), ('S3','Charlie','English',NULL),
('S4','Diana','Maths',70), ('S4','Diana','Science',60), ('S4','Diana','English',95);