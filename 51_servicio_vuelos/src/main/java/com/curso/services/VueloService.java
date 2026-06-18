package com.curso.services;

import com.curso.model.Vuelo;
import java.util.List;

public interface VueloService {

    List<Vuelo> vuelosDisponibles(int plazas);

    void actualizarPlazas(int idVuelo, int plazasReservadas);
}