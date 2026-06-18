package com.curso.model;

public class ReservaRequest {

    private int idVuelo;
    private int idHotel;
    private String nombre;
    private String dni;
    private int totalPersonas;

    public int getIdVuelo() { return idVuelo; }
    public void setIdVuelo(int idVuelo) { this.idVuelo = idVuelo; }

    public int getIdHotel() { return idHotel; }
    public void setIdHotel(int idHotel) { this.idHotel = idHotel; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }

    public int getTotalPersonas() { return totalPersonas; }
    public void setTotalPersonas(int totalPersonas) { this.totalPersonas = totalPersonas; }
}