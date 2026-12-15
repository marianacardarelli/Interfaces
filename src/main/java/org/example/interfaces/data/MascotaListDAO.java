package org.example.interfaces.data;

import org.example.interfaces.models.Mascota;
import org.example.interfaces.models.Visita;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Implementación de {@link MascotaDAO} que guarda los datos en una lista
 * en memoria. No hay persistencia: los datos se pierden al cerrar la aplicación.
 */
public class MascotaListDAO implements MascotaDAO {

    /** Lista donde se guardan las mascotas (cada una con sus visitas dentro). */
    private final List<Mascota> mascotas = new ArrayList<>();

    /** Siguiente identificador que se asignará a una mascota nueva. */
    private Long siguienteId = 1L;

    /** Siguiente identificador que se asignará a una visita nueva. */
    private Long siguienteIdVisita = 1L;

    /**
     * Crea el DAO con los datos de ejemplo: 6 mascotas de 4 especies,
     * algunas con visitas.
     */
    public MascotaListDAO() {
        Mascota toby = save(new Mascota("Toby", "Perro", LocalDate.of(2019, 3, 12), "Ana López", "600123456"));
        Mascota luna = save(new Mascota("Luna", "Gato", LocalDate.of(2021, 7, 5), "Carlos Ruiz", "611987654"));
        save(new Mascota("Rocky", "Perro", LocalDate.of(2017, 1, 30), "Marta Gómez", "622456789"));
        Mascota nube = save(new Mascota("Nube", "Conejo", LocalDate.of(2023, 4, 18), "Lucía Pérez", "633111222"));
        save(new Mascota("Kiwi", "Ave", LocalDate.of(2022, 9, 9), "Javier Sanz", "644333444"));
        save(new Mascota("Misha", "Gato", LocalDate.of(2020, 12, 1), "Elena Díaz", "655777888"));

        registrarVisita(toby.getId(), new Visita(null, LocalDate.of(2026, 5, 10), "Vacunación", 35.0));
        registrarVisita(toby.getId(), new Visita(null, LocalDate.of(2026, 11, 20), "Revisión", 25.0));
        registrarVisita(luna.getId(), new Visita(null, LocalDate.of(2026, 12, 2), "Desparasitación", 20.0));
        registrarVisita(nube.getId(), new Visita(null, LocalDate.of(2026, 10, 15), "Revisión dental", 40.0));
    }

    @Override
    public Optional<Mascota> findById(Long id) {
        for (Mascota mascota : mascotas) {
            if (mascota.getId().equals(id)) {
                return Optional.of(mascota);
            }
        }
        return Optional.empty();
    }

    /**
     * Devuelve una copia de la lista, para poder recorrerla y borrar a la vez.
     */
    @Override
    public List<Mascota> findAll() {
        return new ArrayList<>(mascotas);
    }

    @Override
    public Mascota save(Mascota obj) {
        obj.setId(siguienteId);
        siguienteId++;
        mascotas.add(obj);
        return obj;
    }

    @Override
    public void update(Mascota entity) {
        for (int i = 0; i < mascotas.size(); i++) {
            if (mascotas.get(i).getId().equals(entity.getId())) {
                mascotas.set(i, entity);
            }
        }
    }

    /**
     * Elimina la mascota. Sus visitas desaparecen con ella porque
     * están guardadas dentro de la mascota.
     */
    @Override
    public void deleteById(Long id) {
        for (int i = 0; i < mascotas.size(); i++) {
            if (mascotas.get(i).getId().equals(id)) {
                mascotas.remove(i);
                return;
            }
        }
    }

    @Override
    public void registrarVisita(Long idMascota, Visita visita) {
        Optional<Mascota> encontrada = findById(idMascota);
        if (encontrada.isEmpty()) {
            return;
        }
        Mascota mascota = encontrada.get();

        visita.setId(siguienteIdVisita);
        siguienteIdVisita++;
        mascota.getVisitas().add(visita);

        /* La última visita es la de fecha más reciente */
        if (mascota.getUltimaVisita() == null || visita.getFecha().isAfter(mascota.getUltimaVisita())) {
            mascota.setUltimaVisita(visita.getFecha());
        }
    }
}