package org.juego.modelo.mundo;

import java.util.ArrayList;
import java.util.List;

/**
 * mochila o espacio donde un personaje guarda sus objetos sin pasarse del peso maximo
 */
public class Inventario {
    private final int capacidadMaxima;
    private final List<Objeto> contenido = new ArrayList<>();

    /**
     * crea un inventario nuevo con un limite maximo de peso
     *
     * @param capacidadMaxima peso maximo que aguanta el inventario
     * @throws IllegalArgumentException si la capacidad es menor que cero
     */
    public Inventario(int capacidadMaxima) {
        if (capacidadMaxima < 0) {
            throw new IllegalArgumentException("La capacidad no puede ser negativa.");
        }
        this.capacidadMaxima = capacidadMaxima;
    }

    /**
     * revisa cuanto espacio libre queda y mete el objeto si no se pasa del peso
     *
     * @param objeto el objeto que quieres guardar
     * @throws IllegalStateException si el objeto pesa mas de lo que queda disponible
     */
    public void agregar(Objeto objeto) {
        int capacidadDisponible = capacidadMaxima - obtenerPesoActual();
        if (objeto.getPeso() > capacidadDisponible) {
            throw new IllegalStateException("El objeto supera la capacidad del inventario.");
        }
        contenido.add(objeto);
    }

    /**
     * saca un objeto del inventario
     *
     * @param objeto el objeto que quieres quitar
     * @return true si si estaba y se quito, false si no estaba
     */
    public boolean quitar(Objeto objeto) {
        return contenido.remove(objeto);
    }

    /**
     * suma el peso de todo lo que traes guardado ahorita
     *
     * @return el peso total actual del inventario
     */
    public int obtenerPesoActual() {
        int pesoTotal = 0;
        for (Objeto objeto : contenido) {
            pesoTotal += objeto.getPeso();
        }
        return pesoTotal;
    }

    /**
     * te regresa una copia de la lista con todo lo que hay en el inventario
     *
     * @return lista inmutable con los objetos guardados
     */
    public List<Objeto> listarContenido() {
        return List.copyOf(contenido);
    }
}