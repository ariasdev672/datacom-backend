-- V14__seed_admin_role.sql
-- Asegura que el rol ADMIN exista en la tabla roles.
-- El rol USER ya existe como 'ROLE_USER' desde el arranque inicial del sistema.
--
-- Después de ejecutar esta migración, asigna el rol a un administrador con:
--   INSERT IGNORE INTO users_roles (user_id, role_id)
--   SELECT u.id, r.id FROM users u, roles r
--   WHERE u.username = '<tu_usuario>' AND r.nombre = 'ADMIN';
-- Luego cierra sesión y vuelve a iniciar para obtener el JWT con ROLE_ADMIN.

INSERT INTO roles (nombre, estado, fecha_creacion, usuario_creacion, fecha_actualizacion, usuario_actualizacion)
SELECT 'ADMIN', 1, CURDATE(), 'system', CURDATE(), 'system'
WHERE NOT EXISTS (
    SELECT 1 FROM roles WHERE nombre = 'ADMIN'
);
