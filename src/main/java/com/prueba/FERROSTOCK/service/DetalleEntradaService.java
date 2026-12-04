package com.prueba.FERROSTOCK.service;

import com.prueba.FERROSTOCK.model.DetalleEntrada;
import com.prueba.FERROSTOCK.repository.DetalleEntradaRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DetalleEntradaService {

    private final DetalleEntradaRepository detalleEntradaRepository;

    public DetalleEntradaService(DetalleEntradaRepository detalleEntradaRepository) {
        this.detalleEntradaRepository = detalleEntradaRepository;
    }

    public List<DetalleEntrada> listarDetallesEntrada() {
        return detalleEntradaRepository.findAll();
    }

    public DetalleEntrada guardarDetalleEntrada(DetalleEntrada detalleEntrada) {
        return detalleEntradaRepository.save(detalleEntrada);
    }

    public void eliminarDetalleEntrada(Integer id) {
        detalleEntradaRepository.deleteById(id);
    }
}