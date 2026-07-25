package com.castores.inventario.controller;

import com.castores.inventario.model.Usuario;
import com.castores.inventario.repository.UsuarioRepository;
import com.castores.inventario.service.NegocioException;
import com.castores.inventario.service.ProductoService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/inventario")
public class InventarioController {

    private final ProductoService productoService;
    private final UsuarioRepository usuarioRepository;

    public InventarioController(ProductoService productoService, UsuarioRepository usuarioRepository) {
        this.productoService = productoService;
        this.usuarioRepository = usuarioRepository;
    }

    @GetMapping
    public String verInventario(Model model) {
        model.addAttribute("productos", productoService.listarTodos());
        return "inventario";
    }

    @PostMapping("/agregar")
    public String agregarProducto(@RequestParam String nombre, Model model) {
        try {
            productoService.agregarProducto(nombre);
        } catch (NegocioException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("productos", productoService.listarTodos());
            return "inventario";
        }
        return "redirect:/inventario";
    }

    @PostMapping("/entrada")
    public String registrarEntrada(@RequestParam Integer idProducto,
                                    @RequestParam Integer cantidad,
                                    Authentication authentication,
                                    Model model) {
        try {
            Usuario usuario = usuarioActual(authentication);
            productoService.registrarEntrada(idProducto, cantidad, usuario);
        } catch (NegocioException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("productos", productoService.listarTodos());
            return "inventario";
        }
        return "redirect:/inventario";
    }

    @PostMapping("/baja")
    public String darDeBaja(@RequestParam Integer idProducto) {
        productoService.darDeBaja(idProducto);
        return "redirect:/inventario";
    }

    @PostMapping("/reactivar")
    public String reactivar(@RequestParam Integer idProducto) {
        productoService.reactivar(idProducto);
        return "redirect:/inventario";
    }

    private Usuario usuarioActual(Authentication authentication) {
        String correo = authentication.getName();
        return usuarioRepository.findByCorreo(correo)
            .orElseThrow(() -> new NegocioException("Usuario en sesion no encontrado."));
    }
}
