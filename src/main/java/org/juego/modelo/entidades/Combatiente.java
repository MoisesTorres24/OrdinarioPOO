package org.juego.modelo.entidades;

/**
 * representa cualquier personaje que puede participar en un combate como un enemigo o heroe
 */
public abstract class Combatiente {
    private String nombre;
    private int vidaActual;
    private int vidaMaxima;
    private int nivel;

    /**
     * crea un nuevo combatiente con su vida inicial al máximo
     *
     * @param nombre     nombre del combatiente
     * @param vidaMaxima cantidad máxima de puntos de vida
     * @param nivel      nivel actual del combatiente
     * @throws IllegalArgumentException si la vida máxima es menor que cero
     */

    protected Combatiente(String nombre, int vidaMaxima, int nivel) {

        if (vidaMaxima < 0) {
            throw new IllegalArgumentException("La vida máxima no puede ser negativa.");
        }
        this.nombre = nombre;
        this.vidaActual = vidaMaxima;
        this.vidaMaxima = vidaMaxima;
        this.nivel = nivel;
    }

    /**
     * obtiene el nombre del combatiente
     *
     * @return el nombre del combatiente
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * obtiene los puntos de vida que tiene el combatiente en este momento
     *
     * @return la vida actual
     */
    public int getVidaActual() {
        return vidaActual;
    }

    /**
     * obtiene el límite máximo de vida que puede tener el combatiente
     *
     * @return la vida máxima
     */
    public int getVidaMaxima() {
        return vidaMaxima;
    }

    /**
     * obtiene el nivel del combatiente
     *
     * @return el nivel actual
     */
    public int getNivel() {
        return nivel;
    }

    /**
     * comprueba si el combatiente sigue con vida.
     *
     * @return {@code true} si su vida actual es mayor a cero, o {@code false} si no tiene vida
     */
    public boolean estaVivo() {
        return vidaActual > 0;
    }

    /**
     * resta vida al combatiente tras recibir un golpe
     * si la cantidad es negativa, no hace nada
     *
     * @param cantidad puntos de daño recibidos
     */
    public void recibirDano(int cantidad) {
        if (cantidad < 0) {
            return;
        }

        setVidaActual(vidaActual - cantidad);
    }

    /**
     * realiza un ataque normal contra otro combatiente sin daño extra
     *
     * @param objetivo el combatiente que recibira el ataque
     * @return la cantidad de vida que perdio el objetivo
     */
    public int atacar(Combatiente objetivo) {
        return atacar(objetivo, 0);
    }

    /**
     * realiza un ataque contra otro combatiente sumando un daño extra
     *
     * @param objetivo el combatiente que recibirá el ataque
     * @param bonus    puntos de daño adicionales que se suman al ataque base
     * @return la cantidad real de vida que perdió el objetivo, o {@code 0} si el ataque no tuvo efecto
     */
    public int atacar(Combatiente objetivo, int bonus) {
        if (bonus < 0) {
            return 0;
        }

        int ataqueBase = calcularAtaque();
        if (ataqueBase == 0) {
            return 0;
        }

        int vidaAntes = objetivo.getVidaActual();
        objetivo.recibirDano(ataqueBase + bonus);
        return vidaAntes - objetivo.getVidaActual();
    }

    /**
     * calcula el daño base que hace este combatiente al atacar
     * cada clase hija define su propia forma de calcularlo
     *
     * @return los puntos de daño base del ataque
     */
    public abstract int calcularAtaque();

    /**
     * actualiza la vida actual asegurando que nunca sea menor que cero ni mayor que la vida máxima
     *
     * @param vida nuevo valor de vida a asignar
     */
    protected void setVidaActual(int vida) {
        if (vida < 0) {
            this.vidaActual = 0;
        } else if (vida > vidaMaxima) {
            this.vidaActual = vidaMaxima;
        } else {
            this.vidaActual = vida;
        }
    }
}