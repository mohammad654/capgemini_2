-- V2__Insert_sample_data.sql

INSERT INTO employees (first_name, last_name, email, department, position) VALUES
('John', 'Doe', 'john.doe@capgemini.com', 'Engineering', 'Senior Developer'),
('Jane', 'Smith', 'jane.smith@capgemini.com', 'Engineering', 'Tech Lead'),
('Mike', 'Johnson', 'mike.johnson@capgemini.com', 'Data Science', 'Data Analyst');

INSERT INTO skills (skill_name, description, category) VALUES
('Java', 'Object-oriented programming language', 'Programming'),
('Python', 'High-level programming language', 'Programming'),
('JavaScript', 'Client and server-side scripting', 'Programming'),
('Spring Boot', 'Java-based framework', 'Framework'),
('React', 'JavaScript library for UI', 'Framework');

INSERT INTO employee_skills (employee_id, skill_id) VALUES
(1, 1), (1, 4),
(2, 1), (2, 2), (2, 4), (2, 5),
(3, 2);