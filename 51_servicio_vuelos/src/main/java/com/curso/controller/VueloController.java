package com.curso.controller;

import com.curso.model.Vuelo;
import com.curso.services.VueloService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class VueloController {

    @Autowired
    VueloService service;

    @Operation(summary = "Devuelve vuelos con plazas suficientes para el número indicado")
    @GetMapping("/vuelos/{plazas}")
    public List<Vuelo> vuelosDisponibles(@PathVariable int plazas) {
        return service.vuelosDisponibles(plazas);
    }

    @Operation(summary = "Actualiza las plazas disponibles de un vuelo")
    @PutMapping("/vuelo/{idVuelo}/plazas/{plazasReservadas}")
    public void actualizarPlazas(@PathVariable int idVuelo,
                                 @PathVariable int plazasReservadas) {
        service.actualizarPlazas(idVuelo, plazasReservadas);
    }
}