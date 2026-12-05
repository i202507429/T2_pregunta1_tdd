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

        if (!nombreCliente.trim().matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑ]{4,}$")) {
            return "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";
        }

        if (!fechaReserva.isAfter(LocalDate.now())) {
            return "Debe ingresar una fecha valida";
        }

        return "El registro ha sido exitoso";
    }

    private boolean esCampoVacio(String valor) {
        return valor == null || valor.trim().isEmpty();
    }

    private boolean esHabitacionValida(String numeroHabitacion) {
        return numeroHabitacion.matches("^[1-3][0-9]{2}$");
    }

    private boolean esNombreValido(String nombreCliente) {
        return nombreCliente.trim().matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑ]{4,}$");
    }
}
