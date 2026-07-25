package com.castores.inventario.controller;

import com.castores.inventario.model.Movimiento;
import com.castores.inventario.service.MovimientoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/historico")
public class HistoricoController {

    private final MovimientoService movimientoService;

    public HistoricoController(MovimientoService movimientoService) {
        this.movimientoService = movimientoService;
    }

    @GetMapping
    public String verHistorico(@RequestParam(required = false) String tipo, Model model) {
        Movimiento.Tipo filtro = null;
        if (tipo != null && !tipo.isBlank()) {
            filtro = Movimiento.Tipo.valueOf(tipo.toUpperCase());
        }
        model.addAttribute("movimientos", movimientoService.listar(filtro));
        model.addAttribute("tipoSeleccionado", tipo);
        return "historico";
    }
}
