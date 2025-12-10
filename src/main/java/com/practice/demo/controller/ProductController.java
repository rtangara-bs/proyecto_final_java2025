package com.practice.demo.controller;

import com.practice.demo.exception.TechlabCheckedException;
import com.practice.demo.model.entity.Producto;
import com.practice.demo.service.ProductServiceJPA;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
public class ProductController {

  private final ProductServiceJPA service;

  public ProductController(ProductServiceJPA service) {
    this.service = service;
  }

  @PostMapping
  public ResponseEntity<Producto> crearProducto(@RequestBody Producto producto) {
    return ResponseEntity.status(HttpStatus.CREATED).body(this.service.crearProducto(producto));
  }

  @GetMapping
  public List<Producto> listarProductos(
      @RequestParam(required = false, defaultValue = "") String nombre,
      @RequestParam(required = false, defaultValue = "0") Double precio) {
    return this.service.listarProductos(nombre, precio);
  }

  @PutMapping("/{id}")
  public Producto editarProducto(@PathVariable Long id, @RequestBody Producto producto) {
    return this.service.editarNombreProducto(id, producto);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Producto> borrarProducto(@PathVariable(name = "id") Long productId) {
    try {
      return ResponseEntity.status(HttpStatus.OK).body(this.service.borrarProducto(productId));
    } catch (TechlabCheckedException e) {
      return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
  }
}
