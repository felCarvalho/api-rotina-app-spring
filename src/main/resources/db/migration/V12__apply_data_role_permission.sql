INSERT INTO role (slug, name, created_at, updated_at, deleted_at)
VALUES
    ('GUEST', 'Usuário de teste', NOW(), NOW(),  NULL),
    ('USER', 'Usuário', NOW(), NOW(),  NULL),
    ('ADMIN', 'Administrador', NOW(), NOW(),  NULL)
ON CONFLICT (slug) DO NOTHING;

INSERT INTO permission (slug, name, created_at, updated_at, deleted_at)
VALUES
    ('CREATE', 'Criar', NOW(), NOW(),  NULL),
    ('UPDATE', 'Atualizar', NOW(), NOW(),  NULL),
    ('DELETE', 'Apagar', NOW(), NOW(),  NULL)
    ON CONFLICT (slug) DO NOTHING;

INSERT INTO  rolesPermissions (created_at, updated_at, deleted_at, role_id, permission_id)
VALUES
    (NOW(), NOW(), NULL, 'GUEST', 'CREATE' ),
    (NOW(), NOW(), NULL, 'GUEST', 'UPDATE' ),
    (NOW(), NOW(), NULL, 'USER', 'CREATE' ),
    (NOW(), NOW(), NULL, 'USER', 'UPDATE' ),
    (NOW(), NOW(), NULL, 'USER', 'DELETE' ),
    (NOW(), NOW(), NULL, 'ADMIN', 'CREATE' ),
    (NOW(), NOW(), NULL, 'ADMIN', 'UPDATE' ),
    (NOW(), NOW(), NULL, 'ADMIN', 'DELETE' )
ON CONFLICT (role_id, permission_id) DO NOTHING;




