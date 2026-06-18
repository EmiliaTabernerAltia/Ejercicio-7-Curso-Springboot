package com.curso.services;

import com.curso.dao.ReservaDao;
import com.curso.model.Hotel;
import com.curso.model.Reserva;
import com.curso.model.ReservaRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class ReservaServiceImpl implements ReservaService {

    @Autowired
    ReservaDao dao;

    @Autowired
    RestTemplate restTemplate;

    private final String urlHoteles = "http://servicio-hoteles/";
    private final String urlVuelos  = "http://servicio-vuelos/";

    @Override
    public void reservar(ReservaRequest request) {

        Reserva reserva = new Reserva();
        reserva.setNombreCliente(request.getNombre());
        reserva.setDni(request.getDni());
        reserva.setIdHotel(request.getIdHotel());
        reserva.setIdVuelo(request.getIdVuelo());
        dao.save(reserva);

        restTemplate.put(
                urlVuelos + "vuelo/" + request.getIdVuelo()
                        + "/plazas/" + request.getTotalPersonas(),
                null
        );
    }

    @Override
    public List<Reserva> reservasPorHotel(String nombreHotel) {

        Hotel hotel = restTemplate.getForObject(
                urlHoteles + "hotel/" + nombreHotel,
                Hotel.class
        );

        return dao.findByIdHotel(hotel.getIdHotel());
    }
}