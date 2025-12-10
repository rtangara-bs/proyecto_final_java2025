package com.practice.demo.model.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Producto {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String nombre;
  private double precio;
  private String descripcion;
  private String categoria;

  @Column(name = "IMAGEN_URL")
  private String imagenUrl;

  // método constructor
  public Producto(String nombre, double precio, String descripcion, String categoria, String imagenUrl) {
    this.nombre = nombre;
    this.precio = precio;
    this.descripcion = descripcion;
    this.categoria = categoria;
    this.imagenUrl = imagenUrl;
  }

  public Producto() {
  }
}
