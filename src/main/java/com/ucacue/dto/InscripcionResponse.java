package com.ucacue.dto;

public class InscripcionResponse {
    private Long id;
    private String nombre;
    private String cedula;
    private String email;
    private String colegio;
    private String carrera;
    private Double valorPagar;
    private boolean confirmada;
    
    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    
    public String getCedula() { return cedula; }
    public void setCedula(String cedula) { this.cedula = cedula; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getColegio() { return colegio; }
    public void setColegio(String colegio) { this.colegio = colegio; }
    
    public String getCarrera() { return carrera; }
    public void setCarrera(String carrera) { this.carrera = carrera; }
    
    public Double getValorPagar() { return valorPagar; }
    public void setValorPagar(Double valorPagar) { this.valorPagar = valorPagar; }
    
    public boolean isConfirmada() { return confirmada; }
    public void setConfirmada(boolean confirmada) { this.confirmada = confirmada; }
}