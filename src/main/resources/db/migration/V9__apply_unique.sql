
ALTER TABLE users
ADD UNIQUE (username);

ALTER TABLE category
ADD UNIQUE (title);

ALTER TABLE task
ADD UNIQUE (title);

ALTER TABLE permission
ADD UNIQUE (name),
ADD UNIQUE (slug);

ALTER TABLE role
ADD UNIQUE (name),
ADD UNIQUE (slug);