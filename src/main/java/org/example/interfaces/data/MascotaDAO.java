package org.example.interfaces.data;

import org.example.interfaces.models.Mascota;
import org.example.interfaces.models.Visita;

/**
 * Operaciones de acceso a datos de las mascotas.
 * <p>
 * Incluye las comunes de {@link DAO} y una propia para registrar visitas,
 * ya que las visitas se guardan dentro de cada mascota.
 * </p>
 */
public interface MascotaDAO extends DAO<Mascota> {

    /**
     * Añade una visita a la mascota indicada, le asigna un id y
     * actualiza la fecha de última visita de la mascota.
     *
     * @param idMascota identificador de la mascota
     * @param visita    visita a registrar
     */
    void registrarVisita(Long idMascota, Visita visita);
}