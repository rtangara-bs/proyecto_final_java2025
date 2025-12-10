package com.practice.demo.service;

import com.practice.demo.exception.NotFoundException;
import com.practice.demo.exception.TechlabCheckedException;
import com.practice.demo.exception.ValidationException;
import com.practice.demo.model.entity.Producto;
import com.practice.demo.repository.ProductoRepositoryJPA;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class ProductServiceJPA implements ProductService {

  private final ProductoRepositoryJPA productoRepository;

  public ProductServiceJPA(ProductoRepositoryJPA productoRepository) {
    this.productoRepository = productoRepository;
  }

  public Producto crearProducto(Producto producto) {
    System.out.println("Creando Nuevo Producto");

    // ⚠️ Esta línea genera un error intencional (ArithmeticException).
    // Puedes eliminarla si no la necesitas para pruebas.
    // Integer error = 0 / 0;

    return this.productoRepository.save(producto);
  }

  public List<Producto> listarProductos(String nombre, Double precio) {
    if (!nombre.isEmpty() && precio > 0) {
      return this.productoRepository.findByNombreContainingAndPrecioLessThanEqual(nombre, precio);
    }

    if (!nombre.isEmpty()) {
      return this.productoRepository.findByNombreContaining(nombre);
    }

    if (precio > 0) {
      return this.productoRepository.findByPrecioLessThanEqual(precio);
    }

    return this.productoRepository.findAll();
  }

  public Producto editarNombreProducto(Long id, Producto dataProducto) {
    Producto producto = this.productoRepository.findById(id)
        .orElseThrow(() -> new NotFoundException("no encontramos el producto"));

    if (dataProducto.getNombre() == null || dataProducto.getNombre().isBlank()) {
      System.out.println("No se puede editar el producto porque el nombre no es válido");
      throw new ValidationException(
          "No se puede editar el producto porque el nombre no es válido");
    }

    producto.setNombre(dataProducto.getNombre());
    this.productoRepository.save(producto);

    return producto;
  }

  public Producto borrarProducto(Long id) throws TechlabCheckedException {
    Optional<Producto> productOptional = this.productoRepository.findById(id);
    if (productOptional.isEmpty()) {
      System.out.println("No se puede borrar el producto porque no se encontró");
      throw new TechlabCheckedException("No se puede borrar el producto porque no se encontró");
    }

    Producto producto = productOptional.get();
    this.productoRepository.delete(producto);

    System.out.println("Se borró correctamente el producto con id: " + producto.getId());
    return producto;
  }
}
