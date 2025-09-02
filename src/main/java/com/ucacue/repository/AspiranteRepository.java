package com.ucacue.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ucacue.entity.Aspirante;

import java.util.Optional;

@Repository
public interface AspiranteRepository extends JpaRepository<Aspirante, Long> {
    Optional<Aspirante> findByCedula(String cedula);
    Optional<Aspirante> findByEmail(String email);
    boolean existsByCedula(String cedula);
    boolean existsByEmail(String email);
}