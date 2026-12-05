package com.hotel;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ReservaHotelServiceTest {
    @Test
    void testCamposEnBlanco() {
        ReservaHotelService service = new ReservaHotelService();
        String resultado = service.registrarHabitacion("", "Carlos", LocalDate.now().plusDays(1));
        assertEquals("Debe ingresar los datos requeridos", resultado);
    }

    @Test
    void testNumeroHabitacionInvalido() {
        ReservaHotelService service = new ReservaHotelService();
        String resultado = service.registrarHabitacion("401", "Carlos", LocalDate.now().plusDays(1));
        assertEquals("Ingrese una habitación valida", resultado);
    }

    @Test
    void testNombreClienteInvalido() {
        ReservaHotelService service = new ReservaHotelService();
        String resultado = service.registrarHabitacion("101", "Ana", LocalDate.now().plusDays(1));
        assertEquals("Recuerde que el nombre del cliente debe contener al menos cuatro caracteres", resultado);
    }

    @Test
    void testFechaReservaInvalida() {
        ReservaHotelService service = new ReservaHotelService();
        String resultado = service.registrarHabitacion("101", "Carlos", LocalDate.now());
        assertEquals("Debe ingresar una fecha valida", resultado);
    }

}
