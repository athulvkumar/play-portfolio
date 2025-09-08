# Portfolio schema

# --- !Ups

CREATE TABLE `admin` (
  `username` VARCHAR(50) PRIMARY KEY,
  `password` VARCHAR(100) NOT NULL
);

INSERT INTO admin (username, password)
VALUES ('admin', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi');  -- BCrypt hash for 'admin'

CREATE TABLE `projects` (
  `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
  `name` VARCHAR(255) NOT NULL,
  `tech` VARCHAR(255) NOT NULL,
  `description` TEXT NOT NULL,
  `image` VARCHAR(255),
  `github` VARCHAR(255)
);

CREATE TABLE `skills` (
  `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
  `name` VARCHAR(100) NOT NULL,
  `icon_path` VARCHAR(255),
  `percentage` INT NOT NULL
);

CREATE TABLE `messages` (
  `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
  `name` VARCHAR(100) NOT NULL,
  `email` VARCHAR(100) NOT NULL,
  `message` TEXT NOT NULL,
  `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

# --- !Downs

DROP TABLE messages;
DROP TABLE skills;
DROP TABLE projects;
DROP TABLE admin;