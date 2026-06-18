package com.curso.dao;

import com.curso.model.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ReservaDao extends JpaRepository<Reserva, Integer> {
    List<Reserva> findByIdHotel(int idHotel);
}