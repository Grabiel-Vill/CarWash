-- Seed data for CarWash
USE carwash;

-- Create a dedicated user for the app (optional, adjust password as needed)
-- CREATE USER 'carwash_user'@'localhost' IDENTIFIED BY 'carwash_pass';
-- GRANT ALL PRIVILEGES ON carwash.* TO 'carwash_user'@'localhost';
-- FLUSH PRIVILEGES;

INSERT INTO services (name, price, duration_minutes) VALUES
('Lavado exterior simple', 10.00, 20),
('Lavado completo', 20.00, 40),
('Lavado + encerado', 35.00, 60);

-- Create admin user: username: admin  password: admin123 (bcrypt hash)
-- Hash generated with BCrypt: $2a$10$e0NRZfN0a1v7sYbWhcQZkeu0Y4tW7fWjG5eK3Vqz2jQZ8J6aYQm6K
INSERT INTO users (username, password_hash, role) VALUES
('admin','$2a$10$e0NRZfN0a1v7sYbWhcQZkeu0Y4tW7fWjG5eK3Vqz2jQZ8J6aYQm6K','ADMIN');
