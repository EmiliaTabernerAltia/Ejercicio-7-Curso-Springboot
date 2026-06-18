package com.curso.dao;

import com.curso.model.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HotelDao extends JpaRepository<Hotel, Integer> {

    List<Hotel> findByDisponibleTrue();

    Hotel findByNombre(String nombre);
}