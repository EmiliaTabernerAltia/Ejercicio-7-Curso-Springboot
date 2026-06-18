package com.curso.dao;

import com.curso.model.Vuelo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VueloDao extends JpaRepository<Vuelo, Integer> {

    List<Vuelo> findByPlazasDisponiblesGreaterThanEqual(int plazas);
}