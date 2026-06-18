package com.curso.services;

import com.curso.model.Reserva;
import com.curso.model.ReservaRequest;

import java.util.List;

public interface ReservaService {

    void reservar(ReservaRequest request);

    List<Reserva> reservasPorHotel(String nombreHotel);
}