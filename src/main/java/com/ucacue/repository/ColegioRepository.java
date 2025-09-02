package com.ucacue.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ucacue.entity.Colegio;

import java.util.List;

@Repository
public interface ColegioRepository extends JpaRepository<Colegio, Long> {
    List<Colegio> findAllByOrderByNombreAsc();
}