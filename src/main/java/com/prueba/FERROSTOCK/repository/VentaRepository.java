package com.prueba.FERROSTOCK.repository;

import com.prueba.FERROSTOCK.model.Venta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VentaRepository extends JpaRepository<Venta, Integer> {

}