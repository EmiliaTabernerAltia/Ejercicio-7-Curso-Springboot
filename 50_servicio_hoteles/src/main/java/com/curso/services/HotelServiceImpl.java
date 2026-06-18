package com.curso.services;

import com.curso.dao.HotelDao;
import com.curso.model.Hotel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HotelServiceImpl implements HotelService {

    @Autowired
    HotelDao dao;

    @Override
    public List<Hotel> hotelesDisponibles() {
        return dao.findByDisponibleTrue();
    }

    @Override
    public Hotel hotel(String nombre) {
        return dao.findByNombre(nombre);
    }
}