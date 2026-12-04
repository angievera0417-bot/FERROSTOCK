
package com.prueba.FERROSTOCK.controller;

import com.prueba.FERROSTOCK.model.Producto;
import com.prueba.FERROSTOCK.repository.CategoriaRepository;
import com.prueba.FERROSTOCK.service.ProductoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/productos")
public class ProductoController {

    private final ProductoService productoService;
    private final CategoriaRepository categoriaRepository;

    public ProductoController(ProductoService productoService,
                              CategoriaRepository categoriaRepository) {
        this.productoService = productoService;
        this.categoriaRepository = categoriaRepository;
    }

    @GetMapping
    public String listarProductos(Model model) {
        model.addAttribute("productos", productoService.listarProductos());
        model.addAttribute("categorias", categoriaRepository.findAll());
        return "productos";
    }

    @PostMapping("/guardar")
    public String guardarProducto(Producto producto,
                                  @RequestParam("idCategoria") Integer idCategoria) {
        producto.setCategoria(
            categoriaRepository.findById(idCategoria).orElseThrow()
        );
        productoService.guardarProducto(producto);
        return "redirect:/productos";
    }
}
