CREATE TABLE users (
                        id BIGSERIAL PRIMARY KEY,
                        username VARCHAR(30) NOT NULL UNIQUE,
                        password VARCHAR(80) NOT NULL,
                        email VARCHAR(50) UNIQUE,
                        created TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                        updated TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                        registration_status VARCHAR(30) NOT NULL,
                        last_login TIMESTAMP,
                        deleted BOOLEAN NOT NULL DEFAULT false
);

CREATE TABLE posts (
                        id BIGSERIAL PRIMARY KEY,
                        user_id INTEGER NOT NULL,
                        title VARCHAR(255) NOT NULL,
                        content TEXT NOT NULL,
                        created TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                        updated TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                        deleted BOOLEAN NOT NULL DEFAULT false,
                        likes INTEGER NOT NULL DEFAULT 0,
                        created_by VARCHAR(50),
                        FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
                        UNIQUE (title)
);

INSERT INTO users (username, password, email, created, updated, registration_status, last_login, deleted) VALUES
                        ('First User', '$2a$10$xsOIAbw1.qjmSZGK6o5iJel9f8Q7SyKNBpbgRhJHzw3h6KQJqESeu', 'negri52@gmail.com', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'ACTIVE', CURRENT_TIMESTAMP, false),
                        ('Second User', '$2a$10$HYnP1RaDE.myFlqPYuaOA.dDabR9pVNsF8TehepP.7r/iF6F7sqTS', 'ilka_pidor@gmail.com', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'ACTIVE', CURRENT_TIMESTAMP, false),
                        ('Third User', '$2a$10$EdtE/NLJwfve7lLbbjpFV.53C7EPWOFoRRM3/p3MUaZ8.h7r2zVuu', 'jopa@gmail.com', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'ACTIVE', CURRENT_TIMESTAMP, false);

INSERT INTO posts (user_id, title, content, created, updated, deleted, likes) VALUES
                        (1,'First post', '#1 Post', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, false, 32),
                        (2,'Second post', '#2 Post', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, false, 54);