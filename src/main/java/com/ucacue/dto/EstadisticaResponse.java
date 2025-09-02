package com.ucacue.dto;

import java.util.List;
import java.util.Map;

public class EstadisticaResponse {
    private String carrera;
    private Integer numeroInscritos;
    private List<Map<String, Object>> detallesInscritos;
    
    // Getters y Setters
    public String getCarrera() { return carrera; }
    public void setCarrera(String carrera) { this.carrera = carrera; }
    
    public Integer getNumeroInscritos() { return numeroInscritos; }
    public void setNumeroInscritos(Integer numeroInscritos) { this.numeroInscritos = numeroInscritos; }
    
    public List<Map<String, Object>> getDetallesInscritos() { return detallesInscritos; }
    public void setDetallesInscritos(List<Map<String, Object>> detallesInscritos) { 
        this.detallesInscritos = detallesInscritos; 
    }
}