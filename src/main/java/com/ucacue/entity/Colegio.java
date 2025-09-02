package com.ucacue.entity;

import jakarta.persistence.*;

// Colegio.java
@Entity
@Table(name = "colegios")
public class Colegio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String nombre;
    
    @Column(nullable = false)
    private String ciudad;
    
    @Column(nullable = false)
    private String tipo; // Fiscal, Fiscomisional, Particular
    
    public Colegio() {}
    
    public Colegio(String nombre, String ciudad, String tipo) {
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.tipo = tipo;
    }
    
    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    
    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }
    
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
}