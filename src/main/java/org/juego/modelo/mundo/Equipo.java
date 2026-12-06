package org.juego.modelo.mundo;

import java.util.ArrayList;
import java.util.List;

import org.juego.modelo.entidades.Personaje;

/**
 * grupo donde se juntan hasta tres personajes para pelear juntos
 */
public class Equipo {
    private static final int MAX_MIEMBROS = 3;
    private final List<Personaje> miembros = new ArrayList<>();

    /**
     * mete un personaje al equipo si todavia hay espacio y lo saca de su equipo anterior si tenia uno
     *
     * @param personaje el personaje que se va a unir
     * @throws IllegalStateException si el equipo ya esta lleno con tres miembros
     */
    public void agregarMiembro(Personaje personaje) {
        if (miembros.contains(personaje)) {
            return;
        }
        if (miembros.size() >= MAX_MIEMBROS) {
            throw new IllegalStateException("El equipo ya tiene tres miembros.");
        }

        Equipo anterior = personaje.getEquipoActual();
        if (anterior != null) {
            anterior.removerMiembro(personaje);
        }
        miembros.add(personaje);
        personaje.asignarEquipo(this);
    }

    /**
     * saca a un personaje del equipo y lo deja sin equipo asignado
     *
     * @param personaje el personaje que quieres quitar
     * @return true si si estaba en el equipo y se quito, false si no estaba
     */
    public boolean removerMiembro(Personaje personaje) {
        if (miembros.remove(personaje)) {
            personaje.asignarEquipo(null);
            return true;
        }
        return false;
    }

    /**
     * te regresa una copia de la lista con los miembros del equipo
     *
     * @return lista inmutable con los personajes del equipo
     */
    public List<Personaje> obtenerMiembros() {
        return List.copyOf(miembros);
    }

    /**
     * deshace el equipo dejando a todos sus miembros sin equipo y vaciando la lista
     */
    public void disolver() {
        for (Personaje personaje : miembros) {
            personaje.asignarEquipo(null);
        }
        miembros.clear();
    }
}