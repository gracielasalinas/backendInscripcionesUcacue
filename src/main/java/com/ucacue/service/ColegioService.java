package com.ucacue.service;


import com.ucacue.entity.Colegio;
import com.ucacue.repository.ColegioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ColegioService {
    
    @Autowired
    private ColegioRepository colegioRepository;
    
    public List<Colegio> obtenerTodosColegios() {
        return colegioRepository.findAllByOrderByNombreAsc();
    }
}