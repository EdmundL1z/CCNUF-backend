ALTER TABLE users ADD COLUMN student_id VARCHAR(20) UNIQUE;
UPDATE users SET student_id = '2022214305' WHERE username = 'testuser';
SELECT id, username, student_id FROM users;
