package com.castores.inventario.service;

import com.castores.inventario.model.Movimiento;
import com.castores.inventario.model.Producto;
import com.castores.inventario.model.Usuario;
import com.castores.inventario.repository.MovimientoRepository;
import com.castores.inventario.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;
    private final MovimientoRepository movimientoRepository;

    public ProductoService(ProductoRepository productoRepository, MovimientoRepository movimientoRepository) {
        this.productoRepository = productoRepository;
        this.movimientoRepository = movimientoRepository;
    }

    public List<Producto> listarTodos() {
        return productoRepository.findAll();
    }

    public List<Producto> listarActivos() {
        return productoRepository.findByEstatus(1);
    }

    /** Alta de producto: la cantidad inicial siempre es 0, sin importar lo que envie el formulario. */
    @Transactional
    public Producto agregarProducto(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new NegocioException("El nombre del producto es obligatorio.");
        }
        Producto producto = new Producto();
        producto.setNombre(nombre.trim());
        producto.setCantidad(0);
        producto.setEstatus(1);
        return productoRepository.save(producto);
    }

    /** Entrada de producto: solo permite aumentar. */
    @Transactional
    public void registrarEntrada(Integer idProducto, Integer cantidad, Usuario usuario) {
        if (cantidad == null || cantidad <= 0) {
            throw new NegocioException("La cantidad de entrada debe ser mayor a 0.");
        }
        Producto producto = obtenerOFallar(idProducto);
        producto.setCantidad(producto.getCantidad() + cantidad);
        productoRepository.save(producto);
        registrarMovimiento(producto, usuario, Movimiento.Tipo.ENTRADA, cantidad);
    }

    /** Salida de producto: no puede exceder la cantidad actual en inventario. */
    @Transactional
    public void registrarSalida(Integer idProducto, Integer cantidad, Usuario usuario) {
        if (cantidad == null || cantidad <= 0) {
            throw new NegocioException("La cantidad de salida debe ser mayor a 0.");
        }
        Producto producto = obtenerOFallar(idProducto);
        if (producto.getEstatus() == 0) {
            throw new NegocioException("No se puede sacar inventario de un producto inactivo.");
        }
        if (cantidad > producto.getCantidad()) {
            throw new NegocioException(
                "No se puede sacar una cantidad mayor a la existente en inventario. Disponible: "
                    + producto.getCantidad());
        }
        producto.setCantidad(producto.getCantidad() - cantidad);
        productoRepository.save(producto);
        registrarMovimiento(producto, usuario, Movimiento.Tipo.SALIDA, cantidad);
    }

    /** Baja logica: no elimina el registro, solo cambia el estatus. */
    @Transactional
    public void darDeBaja(Integer idProducto) {
        Producto producto = obtenerOFallar(idProducto);
        producto.setEstatus(0);
        productoRepository.save(producto);
    }

    /** Reactivar un producto dado de baja. */
    @Transactional
    public void reactivar(Integer idProducto) {
        Producto producto = obtenerOFallar(idProducto);
        producto.setEstatus(1);
        productoRepository.save(producto);
    }

    private Producto obtenerOFallar(Integer idProducto) {
        return productoRepository.findById(idProducto)
            .orElseThrow(() -> new NegocioException("El producto no existe."));
    }

    private void registrarMovimiento(Producto producto, Usuario usuario, Movimiento.Tipo tipo, Integer cantidad) {
        Movimiento movimiento = new Movimiento();
        movimiento.setProducto(producto);
        movimiento.setUsuario(usuario);
        movimiento.setTipoMovimiento(tipo);
        movimiento.setCantidad(cantidad);
        movimientoRepository.save(movimiento);
    }
}
