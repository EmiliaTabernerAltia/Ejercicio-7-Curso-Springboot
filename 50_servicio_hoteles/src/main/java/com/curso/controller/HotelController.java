package com.curso.controller;

import com.curso.model.Hotel;
import com.curso.services.HotelService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class HotelController {

    @Autowired
    HotelService service;

    @Operation(summary = "Devuelve la lista de hoteles disponibles")
    @GetMapping("/hoteles")
    public List<Hotel> hotelesDisponibles() {
        return service.hotelesDisponibles();
    }

    @Operation(summary = "Devuelve un hotel a partir de su nombre")
    @GetMapping("/hotel/{nombre}")
    public Hotel hotel(@PathVariable String nombre) {
        return service.hotel(nombre);
    }
}