package org.juego.modelo.entidades;

/**
 * enemigo tipo orco que arranca con un ataque base fijo de cinco puntos
 */
public class Orco extends Enemigo {
    /**
     * crea un orco nuevo con su nombre, vida maxima, nivel y ataque base fijo en cinco
     *
     * @param nombre     como se llama el orco
     * @param vidaMaxima tope de vida que aguanta
     * @param nivel      nivel del orco
     */
    public Orco(String nombre, int vidaMaxima, int nivel) {
        super(nombre, vidaMaxima, nivel, 5);
    }
}