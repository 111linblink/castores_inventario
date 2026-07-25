-- 1.5) Traer todos los productos que tengan una venta.
SELECT DISTINCT p.idProducto, p.nombre, p.precio
FROM productos p
INNER JOIN ventas v ON v.idProducto = p.idProducto;

-- 1.6) Traer todos los productos que tengan ventas y la cantidad total de productos vendidos.
SELECT p.idProducto, p.nombre, SUM(v.cantidad) AS cantidad_total_vendida
FROM productos p
INNER JOIN ventas v ON v.idProducto = p.idProducto
GROUP BY p.idProducto, p.nombre;

-- 1.7) Traer todos los productos (tengan o no ventas) y la suma total ($) vendida por producto.
SELECT p.idProducto, p.nombre,
       COALESCE(SUM(v.cantidad * p.precio), 0) AS total_vendido
FROM productos p
LEFT JOIN ventas v ON v.idProducto = p.idProducto
GROUP BY p.idProducto, p.nombre;
