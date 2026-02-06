CREATE TABLE projects (
                          id BIGSERIAL PRIMARY KEY,
                          title VARCHAR(100) NOT NULL,
                          user_id BIGINT NOT NULL,
                          CONSTRAINT fk_user FOREIGN KEY (user_id) REFERENCES users(id)
);