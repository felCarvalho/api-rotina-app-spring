
CREATE TABLE IF NOT EXISTS users (
    id VARCHAR(50) PRIMARY KEY ,
    name TEXT NOT NULL ,
    created_at TIMESTAMPTZ NOT NULL ,
    updated_at TIMESTAMPTZ NOT NULL ,
    deleted_at TIMESTAMPTZ

);

CREATE TABLE IF NOT EXISTS category (
    id VARCHAR(50) PRIMARY KEY ,
    title TEXT NOT NULL ,
    description TEXT ,
    user_id TEXT NOT NULL ,
    CONSTRAINT fk_user FOREIGN KEY (user_id) REFERENCES users(id),
    created_at TIMESTAMPTZ NOT NULL ,
    updated_at TIMESTAMPTZ NOT NULL ,
    deleted_at TIMESTAMPTZ

);

CREATE TABLE IF NOT EXISTS task (
    id VARCHAR(50) PRIMARY KEY ,
    title TEXT NOT NULL ,
    description TEXT ,
    status VARCHAR(20) NOT NULL CHECK (status IN ('concluida', 'incompleta')),
    created_at TIMESTAMPTZ NOT NULL ,
    updated_at TIMESTAMPTZ NOT NULL ,
    deleted_at TIMESTAMPTZ ,
    user_id TEXT NOT NULL ,
    CONSTRAINT fk_user FOREIGN KEY (user_id) REFERENCES users(id) ,
    category_id TEXT NOT NULL ,
    CONSTRAINT fk_category FOREIGN KEY (category_id) REFERENCES category(id)
);

CREATE TABLE IF NOT EXISTS credential (
    id VARCHAR(50) PRIMARY KEY ,
    identifier TEXT NOT NULL ,
    provider TEXT NOT NULL ,
    created_at TIMESTAMPTZ NOT NULL ,
    updated_at TIMESTAMPTZ NOT NULL ,
    deleted_at TIMESTAMPTZ ,
    user_id TEXT NOT NULL ,
    CONSTRAINT fk_user FOREIGN KEY (user_id) REFERENCES users(id)

);

CREATE TABLE IF NOT EXISTS passHash (
    hash TEXT NOT NULL ,
    created_at TIMESTAMPTZ NOT NULL ,
    updated_at TIMESTAMPTZ NOT NULL ,
    deleted_at TIMESTAMPTZ ,
    user_id TEXT NOT NULL ,
    CONSTRAINT fk_user FOREIGN KEY (user_id) REFERENCES users(id)

);

CREATE TABLE IF NOT EXISTS permission (
    slug VARCHAR(50) NOT NULL PRIMARY KEY ,
    name VARCHAR(50) NOT NULL ,
    created_at TIMESTAMPTZ NOT NULL ,
    updated_at TIMESTAMPTZ NOT NULL ,
    deleted_at TIMESTAMPTZ
);

CREATE TABLE IF NOT EXISTS role (
    slug VARCHAR(50) NOT NULL PRIMARY KEY ,
    name VARCHAR(50) NOT NULL ,
    created_at TIMESTAMPTZ NOT NULL ,
    updated_at TIMESTAMPTZ NOT NULL ,
    deleted_at TIMESTAMPTZ

);

CREATE TABLE IF NOT EXISTS refreshToken (
    id VARCHAR(50) PRIMARY KEY ,
    status VARCHAR(20) NOT NULL CHECK (status IN ('ativo', 'inativo')),
    refreshHash TEXT ,
    created_at TIMESTAMPTZ NOT NULL ,
    updated_at TIMESTAMPTZ NOT NULL ,
    deleted_at TIMESTAMPTZ ,
    user_id TEXT NOT NULL ,
    CONSTRAINT fk_user FOREIGN KEY (user_id) REFERENCES users(id)

);

CREATE TABLE IF NOT EXISTS rolesPermissions (
    created_at TIMESTAMPTZ NOT NULL ,
    updated_at TIMESTAMPTZ NOT NULL ,
    deleted_at TIMESTAMPTZ ,
    role_id VARCHAR(50) NOT NULL ,
    CONSTRAINT fk_role FOREIGN KEY (role_id) REFERENCES role(slug) ,
    permission_id VARCHAR(50) NOT NULL ,
    CONSTRAINT fk_permission FOREIGN KEY (permission_id) REFERENCES permission(slug)
);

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