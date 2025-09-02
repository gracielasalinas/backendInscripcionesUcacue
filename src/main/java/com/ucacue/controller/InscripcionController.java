package com.ucacue.controller;

import com.ucacue.dto.InscripcionRequest;
import com.ucacue.dto.InscripcionResponse;
import com.ucacue.entity.Inscripcion;
import com.ucacue.repository.CarreraRepository;
import com.ucacue.service.ColegioService;
import com.ucacue.service.InscripcionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/inscripciones")
@CrossOrigin(origins = "*")
public class InscripcionController {
    
    @Autowired
    private InscripcionService inscripcionService;
    
    @Autowired
    private ColegioService colegioService;
    
    @Autowired
    private CarreraRepository carreraRepository;
    
    @GetMapping
    public ResponseEntity<?> mostrarFormulario() {
        Map<String, Object> response = new HashMap<>();
        response.put("colegios", colegioService.obtenerTodosColegios());
        response.put("carreras", carreraRepository.findAll());
        
        return ResponseEntity.ok(response);
    }
    
    @PostMapping("/procesar")
    public ResponseEntity<?> procesarInscripcion(@Valid @RequestBody InscripcionRequest request) {
        try {
            InscripcionResponse response = inscripcionService.procesarInscripcion(request);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @PostMapping("/confirmar")
    public ResponseEntity<?> confirmarInscripcion(@Valid @RequestBody InscripcionRequest request) {
        try {
            Inscripcion inscripcion = inscripcionService.confirmarInscripcion(request);
            return ResponseEntity.ok("Inscripción confirmada exitosamente. ID: " + inscripcion.getId());
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}