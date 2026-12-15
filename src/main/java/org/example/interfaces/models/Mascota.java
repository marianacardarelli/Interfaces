package org.example.interfaces.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * Representa a un animal que recibe atención veterinaria en la clínica.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Mascota {

    /** Identificador único de la mascota. */
    private Long id;

    /** Nombre de la mascota. */
    private String nombre;

    /** Tipo de animal (perro, gato, conejo, ave...). */
    private String especie;

    /** Fecha de nacimiento de la mascota. */
    private LocalDate fechaNacimiento;

    /** Nombre del propietario. */
    private String nombreDueno;

    /** Teléfono de contacto del propietario. */
    private String telefonoDueno;

    /** Fecha de la última visita realizada a la clínica. */
    private LocalDate ultimaVisita;
}
