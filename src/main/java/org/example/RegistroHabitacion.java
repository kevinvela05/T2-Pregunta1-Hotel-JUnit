package org.example;

import java.time.LocalDate;

public class RegistroHabitacion {

    public String registrar(String numeroHabitacion, String nombreCliente, LocalDate fechaReserva) {
        if (numeroHabitacion == null || numeroHabitacion.isBlank()
                || nombreCliente == null || nombreCliente.isBlank()
                || fechaReserva == null) {
            return "Debe ingresar los datos requeridos";
        }
        if (!numeroHabitacion.matches("[123][0-9][0-9]")) {
            return "Ingrese una habitación valida";
        }
        if (nombreCliente.chars().filter(Character::isLetter).count() < 4) {
            return "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";
        }
        if (!fechaReserva.isAfter(LocalDate.now())) {
            return "Debe ingresar una fecha valida";
        }
        return "El registro ha sido exitoso";
    }
}