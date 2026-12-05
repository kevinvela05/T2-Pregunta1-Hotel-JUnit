package org.example;

import java.time.LocalDate;

public class RegistroHabitacion {

    static final String MSG_CAMPOS_VACIOS = "Debe ingresar los datos requeridos";
    static final String MSG_HABITACION = "Ingrese una habitación valida";
    static final String MSG_NOMBRE = "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";
    static final String MSG_FECHA = "Debe ingresar una fecha valida";
    static final String MSG_EXITO = "El registro ha sido exitoso";

    public String registrar(String numeroHabitacion, String nombreCliente, LocalDate fechaReserva) {
        if (hayCamposVacios(numeroHabitacion, nombreCliente, fechaReserva)) {
            return MSG_CAMPOS_VACIOS;
        }
        if (!habitacionValida(numeroHabitacion)) {
            return MSG_HABITACION;
        }
        if (!nombreValido(nombreCliente)) {
            return MSG_NOMBRE;
        }
        if (!fechaValida(fechaReserva)) {
            return MSG_FECHA;
        }
        return MSG_EXITO;
    }

    private boolean hayCamposVacios(String habitacion, String nombre, LocalDate fecha) {
        return habitacion == null || habitacion.isBlank()
                || nombre == null || nombre.isBlank()
                || fecha == null;
    }

    private boolean habitacionValida(String habitacion) {
        return habitacion.matches("[123][0-9][0-9]");
    }

    private boolean nombreValido(String nombre) {
        return nombre.chars().filter(Character::isLetter).count() >= 4;
    }

    private boolean fechaValida(LocalDate fecha) {
        return fecha.isAfter(LocalDate.now());
    }
}