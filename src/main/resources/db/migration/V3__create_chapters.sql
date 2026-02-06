CREATE TABLE chapters (
                          id BIGSERIAL PRIMARY KEY,
                          title VARCHAR(100),
                          word_count INT,
                          project_id BIGINT NOT NULL,
                          user_id BIGINT NOT NULL,
                          CONSTRAINT fk_project FOREIGN KEY (project_id) REFERENCES projects(id),
                          CONSTRAINT fk_user FOREIGN KEY (user_id) REFERENCES users(id)
);