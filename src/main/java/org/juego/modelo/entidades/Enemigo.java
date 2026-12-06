package org.juego.modelo.entidades;

/**
 * clase base para los enemigos que pelean contra los personajes y tienen un dano fijo
 */
public abstract class Enemigo extends Combatiente {
    private final int ataqueBase;

    /**
     * crea un enemigo nuevo con sus stats base y el dano fijo con el que pega
     *
     * @param nombre     como se llama el enemigo
     * @param vidaMaxima tope de vida que aguanta
     * @param nivel      nivel del enemigo
     * @param ataqueBase puntos de dano base que hace al atacar
     */
    protected Enemigo(String nombre, int vidaMaxima, int nivel, int ataqueBase) {
        super(nombre, vidaMaxima, nivel);
        this.ataqueBase = ataqueBase;
    }

    /**
     * devuelve el ataque base del enemigo sin calculos extra
     *
     * @return puntos de dano que hace el enemigo
     */
    @Override
    public int calcularAtaque() {
        return ataqueBase;
    }
}