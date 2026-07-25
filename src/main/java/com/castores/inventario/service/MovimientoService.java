package com.castores.inventario.service;

import com.castores.inventario.model.Movimiento;
import com.castores.inventario.repository.MovimientoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovimientoService {

    private final MovimientoRepository movimientoRepository;

    public MovimientoService(MovimientoRepository movimientoRepository) {
        this.movimientoRepository = movimientoRepository;
    }

    public List<Movimiento> listar(Movimiento.Tipo tipo) {
        if (tipo == null) {
            return movimientoRepository.findAllByOrderByFechaDesc();
        }
        return movimientoRepository.findByTipoMovimientoOrderByFechaDesc(tipo);
    }
}
