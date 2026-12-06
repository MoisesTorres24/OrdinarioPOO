package org.juego.modelo.entidades;

/**
 * enemigo tipo dragon que arranca con un ataque base fijo de diez puntos
 */
public class Dragon extends Enemigo {
    /**
     * crea un dragon nuevo con su nombre, vida maxima, nivel y ataque base fijo en diez
     *
     * @param nombre     como se llama el dragon
     * @param vidaMaxima tope de vida que aguanta
     * @param nivel      nivel del dragon
     */
    public Dragon(String nombre, int vidaMaxima, int nivel) {
        super(nombre, vidaMaxima, nivel, 10);
    }
}