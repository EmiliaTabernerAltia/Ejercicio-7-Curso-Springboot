package com.curso.services;

import com.curso.model.Hotel;
import java.util.List;

public interface HotelService {

    List<Hotel> hotelesDisponibles();

    Hotel hotel(String nombre);
}