package com.castores.inventario.controller;

import com.castores.inventario.model.Usuario;
import com.castores.inventario.repository.UsuarioRepository;
import com.castores.inventario.service.NegocioException;
import com.castores.inventario.service.ProductoService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/salida")
public class SalidaController {

    private final ProductoService productoService;
    private final UsuarioRepository usuarioRepository;

    public SalidaController(ProductoService productoService, UsuarioRepository usuarioRepository) {
        this.productoService = productoService;
        this.usuarioRepository = usuarioRepository;
    }

    @GetMapping
    public String verSalida(Model model) {
        model.addAttribute("productos", productoService.listarActivos());
        return "salida";
    }

    @PostMapping
    public String registrarSalida(@RequestParam Integer idProducto,
                                   @RequestParam Integer cantidad,
                                   Authentication authentication,
                                   Model model) {
        try {
            String correo = authentication.getName();
            Usuario usuario = usuarioRepository.findByCorreo(correo)
                .orElseThrow(() -> new NegocioException("Usuario en sesion no encontrado."));
            productoService.registrarSalida(idProducto, cantidad, usuario);
        } catch (NegocioException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("productos", productoService.listarActivos());
            return "salida";
        }
        return "redirect:/salida";
    }
}
