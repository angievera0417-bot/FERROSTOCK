package com.prueba.FERROSTOCK.repository;

import com.prueba.FERROSTOCK.model.DetalleEntrada;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DetalleEntradaRepository extends JpaRepository<DetalleEntrada, Integer> {

}