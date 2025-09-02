package com.ucacue.dto;

import jakarta.validation.constraints.*;

public class InscripcionRequest {
    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;
    
    @NotBlank(message = "La cédula es obligatoria")
    private String cedula;
    
    @Email(message = "El correo electrónico debe ser válido")
    @NotBlank(message = "El correo electrónico es obligatorio")
    private String email;
    
    @NotNull(message = "El colegio es obligatorio")
    private Long colegioId;
    
    @NotNull(message = "La carrera es obligatoria")
    private Long carreraId;
    
    // Getters y Setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    
    public String getCedula() { return cedula; }
    public void setCedula(String cedula) { this.cedula = cedula; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public Long getColegioId() { return colegioId; }
    public void setColegioId(Long colegioId) { this.colegioId = colegioId; }
    
    public Long getCarreraId() { return carreraId; }
    public void setCarreraId(Long carreraId) { this.carreraId = carreraId; }
}