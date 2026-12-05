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

    @Test
    void test2_nombreCorto() {
        String resultado = registro.registrar("101", "Ana", LocalDate.now().plusDays(1));
        assertEquals("Recuerde que el nombre del cliente debe contener al menos cuatro caracteres", resultado);
    }

    @Test
    void test3_fechaNoMayorAHoy() {
        String resultado = registro.registrar("201", "Kevin Marquina", LocalDate.now());
        assertEquals("Debe ingresar una fecha valida", resultado);
    }

    @Test
    void test4_registroExitoso() {
        String resultado = registro.registrar("302", "Kevin Marquina", LocalDate.now().plusDays(2));
        assertEquals("El registro ha sido exitoso", resultado);
    }

    @Test
    void test5_camposEnBlanco() {
        String resultado = registro.registrar("", "", null);
        assertEquals("Debe ingresar los datos requeridos", resultado);
    }
}