package com.curso.controller;

import com.curso.model.Reserva;
import com.curso.model.ReservaRequest;
import com.curso.services.ReservaService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ReservaController {

    @Autowired
    ReservaService service;

    @Operation(summary = "Realiza una reserva y actualiza plazas del vuelo")
    @PostMapping("/reservar")
    public void reservar(@RequestBody ReservaRequest request) {
        service.reservar(request);
    }

    @Operation(summary = "Devuelve las reservas de un hotel (solo ADMIN)")
    @GetMapping("/reservas/{nombreHotel}")
    public List<Reserva> reservasPorHotel(@PathVariable String nombreHotel) {
        return service.reservasPorHotel(nombreHotel);
    }
}