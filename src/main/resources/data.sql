CREATE TABLE IF NOT EXISTS users (
  id BIGINT PRIMARY KEY,
  name VARCHAR(100)
);

CREATE TABLE IF NOT EXISTS courses (
  id BIGINT PRIMARY KEY,
  title VARCHAR(200)
);

CREATE TABLE IF NOT EXISTS enrollments (
  id BIGINT PRIMARY KEY,
  user_id BIGINT,
  course_id BIGINT
);

CREATE TABLE IF NOT EXISTS course_ratings (
  id BIGINT PRIMARY KEY,
  user_id BIGINT,
  course_id BIGINT,
  rating INT,
  UNIQUE(user_id, course_id)
);

INSERT INTO users (id, name) VALUES (1, 'Alice');
INSERT INTO users (id, name) VALUES (2, 'Bob');
INSERT INTO courses (id, title) VALUES (10, 'Java 101');
INSERT INTO enrollments (id, user_id, course_id) VALUES (100, 1, 10);
