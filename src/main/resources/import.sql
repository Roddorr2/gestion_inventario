-- Inserciones para Usuarios
INSERT INTO usuarios (nombre_completo, username, password, rol, activo) VALUES ('Administrador del Sistema', 'admin', 'admin123', 'ADMIN', true);
INSERT INTO usuarios (nombre_completo, username, password, rol, activo) VALUES ('Operador de Almacén', 'operador', 'operador123', 'OPERADOR', true);

-- Inserciones para Categorías
INSERT INTO categorias (nombre) VALUES ('Electrónica');
INSERT INTO categorias (nombre) VALUES ('Cómputo');
INSERT INTO categorias (nombre) VALUES ('Oficina');
INSERT INTO categorias (nombre) VALUES ('Accesorios');

-- Inserciones para Proveedores
INSERT INTO proveedores (nombre, ruc, direccion, telefono, correo) VALUES ('Tech Distributor S.A.', '20112233445', 'Av. La República 456, Lima', '987654321', 'ventas@techdistributor.pe');
INSERT INTO proveedores (nombre, ruc, direccion, telefono, correo) VALUES ('Global Supplies S.A.C.', '20556677889', 'Calle Las Magnolias 789, San Isidro', '912345678', 'contacto@globalsupplies.pe');

-- Inserciones para Ubicaciones de Almacén
INSERT INTO ubicaciones_almacen (zona, estante, nivel) VALUES ('Zona A', 'Estante 01', 'Nivel 02');
INSERT INTO ubicaciones_almacen (zona, estante, nivel) VALUES ('Zona B', 'Estante 03', 'Nivel 01');
INSERT INTO ubicaciones_almacen (zona, estante, nivel) VALUES ('Zona C', 'Estante 05', 'Nivel 04');

-- Inserciones para Productos
INSERT INTO productos (codigo, nombre, precio_unitario, stock_actual, stock_minimo, descripcion, id_categoria, id_ubicacion) VALUES ('PROD001', 'Laptop ASUS ROG 16GB', 3500.0, 10, 5, 'Laptop gaming ASUS ROG Zephyrus', 2, 1);
INSERT INTO productos (codigo, nombre, precio_unitario, stock_actual, stock_minimo, descripcion, id_categoria, id_ubicacion) VALUES ('PROD002', 'Mouse Inalámbrico Logitech', 75.0, 50, 10, 'Mouse ergonómico Logitech MX Master 3', 4, 1);
INSERT INTO productos (codigo, nombre, precio_unitario, stock_actual, stock_minimo, descripcion, id_categoria, id_ubicacion) VALUES ('PROD003', 'Monitor Samsung 27"', 950.0, 4, 6, 'Monitor curvo Samsung 1080p', 1, 2);
