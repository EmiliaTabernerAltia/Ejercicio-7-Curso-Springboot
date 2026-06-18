package com.curso.services;

import com.curso.dao.VueloDao;
import com.curso.model.Vuelo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VueloServiceImpl implements VueloService {

    @Autowired
    VueloDao dao;

    @Override
    public List<Vuelo> vuelosDisponibles(int plazas) {
        return dao.findByPlazasDisponiblesGreaterThanEqual(plazas);
    }

    @Override
    public void actualizarPlazas(int idVuelo, int plazasReservadas) {
        Vuelo vuelo = dao.findById(idVuelo).orElseThrow();
        vuelo.setPlazasDisponibles(vuelo.getPlazasDisponibles() - plazasReservadas);
        dao.save(vuelo);
    }
}