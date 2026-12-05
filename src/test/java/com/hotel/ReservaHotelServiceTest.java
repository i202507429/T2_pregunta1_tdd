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
}
