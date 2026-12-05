package org.example;

import java.time.LocalDate;

public class RegistroHabitacion {

    public String registrar(String numeroHabitacion, String nombreCliente, LocalDate fechaReserva) {
        if (!numeroHabitacion.matches("[123][0-9][0-9]")) {
            return "Ingrese una habitación valida";
        }
        return null;
    }
}