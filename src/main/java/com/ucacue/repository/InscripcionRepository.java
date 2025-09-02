package com.ucacue.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ucacue.entity.Inscripcion;

import java.util.List;

@Repository
public interface InscripcionRepository extends JpaRepository<Inscripcion, Long> {
    List<Inscripcion> findByCarreraId(Long carreraId);

    boolean existsByAspiranteCedula(String cedula);

    boolean existsByAspiranteEmail(String email);
}