CREATE TABLE posts (
                        id BIGSERIAL PRIMARY KEY,
                        title VARCHAR(255) NOT NULL,
                        content TEXT NOT NULL,
                        created TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                        likes INTEGER NOT NULL DEFAULT 0,
                        UNIQUE (title)
);

INSERT INTO posts (title, content, created, likes) VALUES
                        ('First post', '#1 Post', CURRENT_TIMESTAMP, 32),
                        ('Second post', '#2 Post', CURRENT_TIMESTAMP, 54);