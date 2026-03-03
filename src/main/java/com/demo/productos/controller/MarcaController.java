package com.demo.productos.controller;

import com.demo.productos.model.Marca;
import com.demo.productos.service.MarcaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/marcas")
public class MarcaController {

    @Autowired
    private MarcaService marcaService;

    // ===================== VISTAS =====================

    // GET /marcas → muestra listar-marca.html
    @GetMapping
    public String listar() {
        return "listar-marca";
    }

    // GET /marcas/crear → muestra crear-marca.html
    @GetMapping("/crear")
    public String crear() {
        return "crear-marca";
    }

    // GET /marcas/editar → muestra editar-marca.html
    @GetMapping("/editar")
    public String editar() {
        return "editar-marca";
    }

    // ===================== API REST (JSON) =====================

    // GET /marcas/api → listar todas
    @GetMapping("/api")
    @ResponseBody
    public List<Marca> listarApi() {
        return marcaService.listarTodos();
    }

    // GET /marcas/api/{id} → buscar por id
    @GetMapping("/api/{id}")
    @ResponseBody
    public ResponseEntity<Marca> buscarPorId(@PathVariable Long id) {
        return marcaService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /marcas/api → crear marca
    @PostMapping("/api")
    @ResponseBody
    public Marca guardar(@RequestBody Marca marca) {
        return marcaService.guardar(marca);
    }

    // PUT /marcas/api/{id} → actualizar marca
    @PutMapping("/api/{id}")
    @ResponseBody
    public ResponseEntity<Marca> actualizar(@PathVariable Long id, @RequestBody Marca marca) {
        try {
            return ResponseEntity.ok(marcaService.actualizar(id, marca));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // DELETE /marcas/api/{id} → eliminar marca
    @DeleteMapping("/api/{id}")
    @ResponseBody
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        marcaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
