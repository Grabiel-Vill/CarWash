-- Flyway V2 migration: seed data for CarWash
USE carwash;

INSERT INTO services (name, price, duration_minutes) VALUES
('Lavado exterior simple', 10.00, 20),
('Lavado completo', 20.00, 40),
('Lavado + encerado', 35.00, 60);

-- Create admin user: username: admin  password: admin123 (bcrypt hash)
INSERT INTO users (username, password_hash, role) VALUES
('admin','$2a$10$e0NRZfN0a1v7sYbWhcQZkeu0Y4tW7fWjG5eK3Vqz2jQZ8J6aYQm6K','ADMIN');
