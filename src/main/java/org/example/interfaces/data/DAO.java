package org.example.interfaces.data;

import java.util.List;
import java.util.Optional;

/**
 * Operaciones comunes de acceso a datos para una entidad.
 *
 * @param <T> tipo de la entidad
 */
public interface DAO<T> {

    /**
     * Busca una entidad por su identificador.
     *
     * @param id identificador
     * @return la entidad encontrada, o vacío si no existe
     */
    Optional<T> findById(Long id);

    /**
     * Devuelve todas las entidades.
     *
     * @return lista con todas las entidades
     */
    List<T> findAll();

    /**
     * Guarda una entidad nueva y le asigna un identificador.
     *
     * @param obj entidad a guardar
     * @return la entidad guardada con su identificador
     */
    T save(T obj);

    /**
     * Actualiza una entidad existente.
     *
     * @param entity entidad con los datos nuevos
     */
    void update(T entity);

    /**
     * Elimina la entidad con el identificador indicado.
     *
     * @param id identificador de la entidad a eliminar
     */
    void deleteById(Long id);
}
