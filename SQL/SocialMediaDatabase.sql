CREATE DATABASE SocialmediaApp;
USE SocialmediaApp;


CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    email VARCHAR(100) UNIQUE,
    password VARCHAR(255)
);

CREATE TABLE profiles (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT,
    bio TEXT,
    profile_picture VARCHAR(255),
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

CREATE TABLE posts (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT,
    content TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id)
    
);

ALTER TABLE posts
ADD privacy ENUM('PUBLIC','FRIENDS','PRIVATE') DEFAULT 'PUBLIC';

ALTER TABLE posts 
ADD image_path VARCHAR(255);

CREATE TABLE friends (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT,
    friend_id INT,
    status ENUM('PENDING','ACCEPTED')
);
DROP TABLE likes;
CREATE TABLE likes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT,
    post_id INT,
    FOREIGN KEY (user_id) REFERENCES users(id),
    FOREIGN KEY (post_id) REFERENCES posts(id)
);

ALTER TABLE likes 
ADD created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP;


CREATE TABLE comments (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT,
    post_id INT,
    comment TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id),
    FOREIGN KEY (post_id) REFERENCES posts(id)
)

CREATE INDEX idx_user_name ON users(name);
CREATE INDEX idx_post_content ON posts(content(255));


CREATE TABLE notifications (
    id INT AUTO_INCREMENT PRIMARY KEY,
    sender_id INT,
    receiver_id INT,
    type ENUM('LIKE','COMMENT','FRIEND_REQUEST'),
    post_id INT NULL,
    message TEXT,
    is_read BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (sender_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (receiver_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (post_id) REFERENCES posts(id) ON DELETE CASCADE
);

INSERT INTO users (name, email, password_hash)
VALUES
('raana', 'raana@gmail.com', '$2a$10$CwTycUXWue0Thq9StjUM0uJ8/K/Uc7DWjAqV6yh0TlG3p0UePz0fG'),
('Sara', 'sara@gmail.com', '$2a$10$CwTycUXWue0Thq9StjUM0uJ8/K/Uc7DWjAqV6yh0TlG3p0UePz0fG'),
('Ali',  'ali@gmail.com',  '$2a$10$CwTycUXWue0Thq9StjUM0uJ8/K/Uc7DWjAqV6yh0TlG3p0UePz0fG');

INSERT INTO posts (user_id, content, privacy, created_at)
VALUES
(1, 'Hello everyone! This is Raana\'s first post.', 'PUBLIC', NOW()),
(1, 'Private thoughts...', 'PRIVATE', NOW()),
(2, 'Sara here, enjoying my day!', 'FRIENDS', NOW()),
(2, 'Another public post from Sara.', 'PUBLIC', NOW()),
(3, 'Ali checking in!', 'PUBLIC', NOW()),
(3, 'Ali\'s private notes.', 'PRIVATE', NOW());

SELECT * FROM users;

