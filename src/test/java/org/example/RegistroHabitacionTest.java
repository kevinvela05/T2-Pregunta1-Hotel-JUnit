package org.example;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.assertEquals;

class RegistroHabitacionTest {

    private final RegistroHabitacion registro = new RegistroHabitacion();

    @Test
    void test1_habitacionInvalida() {
        String resultado = registro.registrar("401", "Kevin Marquina", LocalDate.now().plusDays(1));
        assertEquals("Ingrese una habitación valida", resultado);
    }


}