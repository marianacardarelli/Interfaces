package org.example.interfaces.models;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Representa a un animal que recibe atención veterinaria en la clínica.
 * <p>
 * Relación 1:N: una mascota tiene una lista con todas sus visitas.
 * </p>
 */
@Data
@NoArgsConstructor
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

    /** Fecha de la última visita realizada a la clínica (null si no tiene visitas). */
    private LocalDate ultimaVisita;

    /** Visitas de la mascota a lo largo de su vida. */
    private List<Visita> visitas = new ArrayList<>();

    /**
     * Crea una mascota sin visitas. El id lo asigna el DAO al guardarla.
     *
     * @param nombre          nombre de la mascota
     * @param especie         tipo de animal
     * @param fechaNacimiento fecha de nacimiento
     * @param nombreDueno     nombre del propietario
     * @param telefonoDueno   teléfono del propietario
     */
    public Mascota(String nombre, String especie, LocalDate fechaNacimiento, String nombreDueno, String telefonoDueno) {
        this.nombre = nombre;
        this.especie = especie;
        this.fechaNacimiento = fechaNacimiento;
        this.nombreDueno = nombreDueno;
        this.telefonoDueno = telefonoDueno;
    }
}