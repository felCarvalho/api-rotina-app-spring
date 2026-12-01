CREATE TABLE IF NOT EXISTS userRole (
    created_at TIMESTAMPTZ NOT NULL ,
    updated_at TIMESTAMPTZ NOT NULL ,
    deleted_at TIMESTAMPTZ ,
    user_id VARCHAR(50) NOT NULL ,
    role_id VARCHAR(20) NOT NULL ,
    PRIMARY KEY (user_id, role_id) ,
    CONSTRAINT fk_user FOREIGN KEY (user_id) REFERENCES users(id) ,
    CONSTRAINT fk_role FOREIGN KEY (role_id) REFERENCES role(slug)
);