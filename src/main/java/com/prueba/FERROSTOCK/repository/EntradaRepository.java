package com.prueba.FERROSTOCK.repository;

import com.prueba.FERROSTOCK.model.Entrada;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EntradaRepository extends JpaRepository<Entrada, Integer> {

}