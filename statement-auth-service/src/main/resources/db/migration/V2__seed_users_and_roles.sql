-- Insert roles safely
INSERT INTO roles (name)
SELECT 'ROLE_ADMIN'
    WHERE NOT EXISTS (
    SELECT 1 FROM roles WHERE name = 'ROLE_ADMIN'
);

INSERT INTO roles (name)
SELECT 'ROLE_CUSTOMER'
    WHERE NOT EXISTS (
    SELECT 1 FROM roles WHERE name = 'ROLE_CUSTOMER'
);

-- Insert users
INSERT INTO users (username, password, enabled)
SELECT 'admin',
       '$2a$12$JOvmG6X2WBFWwH.Zb0K3TuRWeoMdjbxVPRzszUUad2QrL9cZK4WoK',
       true
    WHERE NOT EXISTS (
    SELECT 1 FROM users WHERE username = 'admin'
);

INSERT INTO users (username, password, enabled)
SELECT 'customer1',
       '$2a$12$7guzGpSejLF/0yeey7bKhea.3VcbkVEkd9Ak7WqbmPba5JbCYfy7y',
       true
    WHERE NOT EXISTS (
    SELECT 1 FROM users WHERE username = 'customer1'
);

-- Map roles safely
INSERT INTO user_roles (user_id, role_id)
SELECT u.id, r.id
FROM users u, roles r
WHERE u.username = 'admin'
  AND r.name = 'ROLE_ADMIN'
  AND NOT EXISTS (
    SELECT 1 FROM user_roles ur
    WHERE ur.user_id = u.id AND ur.role_id = r.id
);

INSERT INTO user_roles (user_id, role_id)
SELECT u.id, r.id
FROM users u, roles r
WHERE u.username = 'customer1'
  AND r.name = 'ROLE_CUSTOMER'
  AND NOT EXISTS (
    SELECT 1 FROM user_roles ur
    WHERE ur.user_id = u.id AND ur.role_id = r.id
);
