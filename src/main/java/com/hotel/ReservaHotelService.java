package com.hotel;

import java.time.LocalDate;

public class ReservaHotelService {
    public String registrarHabitacion(String numeroHabitacion, String nombreCliente, LocalDate fechaReserva) {
        if (numeroHabitacion == null || numeroHabitacion.trim().isEmpty() ||
                nombreCliente == null || nombreCliente.trim().isEmpty() ||
                fechaReserva == null) {
            return "Debe ingresar los datos requeridos";
        }

        if (!numeroHabitacion.matches("^[1-3][0-9]{2}$")) {
            return "Ingrese una habitación valida";
        }

        return "";
    }
}
