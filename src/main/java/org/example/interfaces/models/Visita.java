package org.example.interfaces.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * Representa una consulta, revisión o tratamiento realizado a una mascota.
 * <p>
 * Cada visita está dentro de la lista de visitas de una única mascota.
 * </p>
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Visita {

    /** Identificador único de la visita. */
    private Long id;

    /** Fecha en la que se realizó la consulta. */
    private LocalDate fecha;

    /** Razón de la visita (vacunación, revisión, cirugía...). */
    private String motivo;

    /** Coste de la atención veterinaria. */
    private double importe;
}