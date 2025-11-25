package com.exemplo.springcachedemo.controller;

import com.exemplo.springcachedemo.service.UsuarioService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")  // <-- OBRIGATÓRIO!
public class UsuarioController {

    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    @GetMapping("/usuario/{id}")
    public String buscar(@PathVariable Integer id) {
        return service.buscarUsuarioPorId(id);
    }

    @GetMapping("/limpar-cache")
    public String limpar() {
        service.limparCache();
        return "Cache limpo!";
    }
}
