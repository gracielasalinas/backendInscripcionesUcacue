package com.ucacue.service;

import com.ucacue.entity.*;

import com.ucacue.dto.InscripcionRequest;
import com.ucacue.dto.InscripcionResponse;
import com.ucacue.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class InscripcionService {
    
    private static final double VALOR_BASE = 100.0;
    private static final double DESCUENTO_FISCAL = 0.03;
    
    @Autowired
    private InscripcionRepository inscripcionRepository;
    
    @Autowired
    private AspiranteRepository aspiranteRepository;
    
    @Autowired
    private ColegioRepository colegioRepository;
    
    @Autowired
    private CarreraRepository carreraRepository;
    
    public InscripcionResponse procesarInscripcion(InscripcionRequest request) {
        // Verificar si el aspirante ya existe
        Optional<Aspirante> aspiranteExistente = aspiranteRepository.findByCedula(request.getCedula());
        Aspirante aspirante;
        
        if (aspiranteExistente.isPresent()) {
            aspirante = aspiranteExistente.get();
            // Validar que los datos coincidan
            if (!aspirante.getEmail().equals(request.getEmail()) || 
                !aspirante.getNombre().equals(request.getNombre())) {
                throw new RuntimeException("Los datos no coinciden con un aspirante existente");
            }
        } else {
            // Crear nuevo aspirante
            Colegio colegio = colegioRepository.findById(request.getColegioId())
                    .orElseThrow(() -> new RuntimeException("Colegio no encontrado"));
            
            aspirante = new Aspirante();
            aspirante.setNombre(request.getNombre());
            aspirante.setCedula(request.getCedula());
            aspirante.setEmail(request.getEmail());
            aspirante.setColegio(colegio);
            aspirante = aspiranteRepository.save(aspirante);
        }
        
        // Obtener carrera
        Carrera carrera = carreraRepository.findById(request.getCarreraId())
                .orElseThrow(() -> new RuntimeException("Carrera no encontrada"));
        
        // Calcular valor a pagar
        double valorPagar = calcularValorInscripcion(aspirante.getColegio().getTipo());
        
        // Crear respuesta
        InscripcionResponse response = new InscripcionResponse();
        response.setNombre(aspirante.getNombre());
        response.setCedula(aspirante.getCedula());
        response.setEmail(aspirante.getEmail());
        response.setColegio(aspirante.getColegio().getNombre() + " - " + aspirante.getColegio().getCiudad());
        response.setCarrera(carrera.getNombre());
        response.setValorPagar(valorPagar);
        response.setConfirmada(false);
        
        return response;
    }
    
    public Inscripcion confirmarInscripcion(InscripcionRequest request) {
        // Obtener o crear aspirante
        Optional<Aspirante> aspiranteExistente = aspiranteRepository.findByCedula(request.getCedula());
        Aspirante aspirante;
        
        if (aspiranteExistente.isPresent()) {
            aspirante = aspiranteExistente.get();
        } else {
            Colegio colegio = colegioRepository.findById(request.getColegioId())
                    .orElseThrow(() -> new RuntimeException("Colegio no encontrado"));
            
            aspirante = new Aspirante();
            aspirante.setNombre(request.getNombre());
            aspirante.setCedula(request.getCedula());
            aspirante.setEmail(request.getEmail());
            aspirante.setColegio(colegio);
            aspirante = aspiranteRepository.save(aspirante);
        }
        
        // Obtener carrera
        Carrera carrera = carreraRepository.findById(request.getCarreraId())
                .orElseThrow(() -> new RuntimeException("Carrera no encontrada"));
        
        // Calcular valor a pagar
        double valorPagar = calcularValorInscripcion(aspirante.getColegio().getTipo());
        
        // Crear inscripción
        Inscripcion inscripcion = new Inscripcion();
        inscripcion.setAspirante(aspirante);
        inscripcion.setCarrera(carrera);
        inscripcion.setValorPagar(valorPagar);
        inscripcion.setFechaInscripcion(LocalDateTime.now());
        inscripcion.setEstado("CONFIRMADA");
        
        // Actualizar número de estudiantes en la carrera
        carrera.setNumeroEstudiantes(carrera.getNumeroEstudiantes() + 1);
        carreraRepository.save(carrera);
        
        return inscripcionRepository.save(inscripcion);
    }
    
    public void cancelarInscripcion(Long inscripcionId) {
        Inscripcion inscripcion = inscripcionRepository.findById(inscripcionId)
                .orElseThrow(() -> new RuntimeException("Inscripción no encontrada"));
        
        // Disminuir contador de estudiantes en la carrera
        Carrera carrera = inscripcion.getCarrera();
        carrera.setNumeroEstudiantes(carrera.getNumeroEstudiantes() - 1);
        carreraRepository.save(carrera);
        
        // Cambiar estado de la inscripción
        inscripcion.setEstado("CANCELADA");
        inscripcionRepository.save(inscripcion);
    }
    
    private double calcularValorInscripcion(String tipoColegio) {
        double valor = VALOR_BASE;
        
        if ("Fiscal".equalsIgnoreCase(tipoColegio) || 
            "Fiscomisional".equalsIgnoreCase(tipoColegio)) {
            valor -= VALOR_BASE * DESCUENTO_FISCAL;
        }
        
        return Math.round(valor * 100.0) / 100.0;
    }
    
    public List<Inscripcion> obtenerInscripcionesPorCarrera(Long carreraId) {
        return inscripcionRepository.findByCarreraId(carreraId);
    }
    
    public List<Inscripcion> obtenerTodasInscripciones() {
        return inscripcionRepository.findAll();
    }
}