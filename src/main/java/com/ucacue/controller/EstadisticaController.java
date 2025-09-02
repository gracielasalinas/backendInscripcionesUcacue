package com.ucacue.controller;


import com.ucacue.entity.*;

import com.ucacue.repository.CarreraRepository;
import com.ucacue.service.InscripcionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/estadisticas-de-inscripciones")
@CrossOrigin(origins = "*")
public class EstadisticaController {
    
    @Autowired
    private CarreraRepository carreraRepository;
    
    @Autowired
    private InscripcionService inscripcionService;
    
    @GetMapping
    public ResponseEntity<List<Carrera>> obtenerEstadisticas() {
        List<Carrera> carreras = carreraRepository.findAll();
        return ResponseEntity.ok(carreras);
    }
    
    @GetMapping("/carrera/{carreraId}")
    public ResponseEntity<?> obtenerDetalleCarrera(@PathVariable Long carreraId) {
        try {
            List<Inscripcion> inscripciones = inscripcionService.obtenerInscripcionesPorCarrera(carreraId);
            
            List<Map<String, Object>> detalles = inscripciones.stream()
                .filter(insc -> "CONFIRMADA".equals(insc.getEstado()))
                .map(insc -> {
                    Map<String, Object> detalle = new HashMap<>();
                    detalle.put("nombre", insc.getAspirante().getNombre());
                    detalle.put("cedula", insc.getAspirante().getCedula());
                    detalle.put("email", insc.getAspirante().getEmail());
                    detalle.put("tipoColegio", insc.getAspirante().getColegio().getTipo());
                    detalle.put("valorPagar", insc.getValorPagar());
                    detalle.put("fechaInscripcion", insc.getFechaInscripcion());
                    return detalle;
                })
                .collect(Collectors.toList());
            
            return ResponseEntity.ok(detalles);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @GetMapping("/todas")
    public ResponseEntity<?> obtenerTodasInscripciones() {
        try {
            List<Inscripcion> inscripciones = inscripcionService.obtenerTodasInscripciones();
            
            List<Map<String, Object>> detalles = inscripciones.stream()
                .map(insc -> {
                    Map<String, Object> detalle = new HashMap<>();
                    detalle.put("id", insc.getId());
                    detalle.put("aspirante", insc.getAspirante().getNombre());
                    detalle.put("cedula", insc.getAspirante().getCedula());
                    detalle.put("carrera", insc.getCarrera().getNombre());
                    detalle.put("valorPagar", insc.getValorPagar());
                    detalle.put("estado", insc.getEstado());
                    detalle.put("fechaInscripcion", insc.getFechaInscripcion());
                    return detalle;
                })
                .collect(Collectors.toList());
            
            return ResponseEntity.ok(detalles);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}