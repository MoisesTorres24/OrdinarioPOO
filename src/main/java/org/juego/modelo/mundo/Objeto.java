package org.juego.modelo.mundo;

import org.juego.modelo.entidades.Personaje;

/**
 * clase base para cualquier cosa que se pueda guardar en el inventario y usar
 */
public abstract class Objeto {
    private final String nombre;
    private final int peso;

    /**
     * crea un objeto nuevo con su nombre y lo que pesa
     *
     * @param nombre como se llama el objeto
     * @param peso   cuanto espacio de peso ocupa en el inventario
     * @throws IllegalArgumentException si el peso es menor que cero
     */
    protected Objeto(String nombre, int peso) {
        if (peso < 0) {
            throw new IllegalArgumentException("El peso no puede ser negativo.");
        }
        this.nombre = nombre;
        this.peso = peso;
    }

    /**
     * te dice como se llama el objeto
     *
     * @return el nombre del objeto
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * te devuelve cuanto pesa el objeto
     *
     * @return el peso del objeto
     */
    public int getPeso() {
        return peso;
    }

    /**
     * ejecuta lo que hace el objeto cuando un personaje lo usa
     *
     * @param personaje el personaje que va a usar el objeto
     */
    public abstract void usar(Personaje personaje);
}