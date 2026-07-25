USE castores_inventario;

-- Password real: admin123 (hash BCrypt)
INSERT INTO usuarios (nombre, correo, contrasena, idRol, estatus)
VALUES ('Administrador Demo', 'admin@castores.com',
        '$2b$12$6WwP5GFqGYRr2TjfZqnH9.DY3oPQz6gK7Z098tkpexcIHtgECuPby',
        (SELECT idRol FROM roles WHERE nombre = 'ADMINISTRADOR'), 1);

-- Password real: almacen123 (hash BCrypt)
INSERT INTO usuarios (nombre, correo, contrasena, idRol, estatus)
VALUES ('Almacenista Demo', 'almacen@castores.com',
        '$2b$12$NxzwL/EOK2UU/sJ7i6v/2.23CujKvIoMcXYWML1BkWrZh7UpCnqHy',
        (SELECT idRol FROM roles WHERE nombre = 'ALMACENISTA'), 1);
