package org.juego.modelo.mundo;

import org.juego.modelo.entidades.Personaje;

/**
 * objeto que sirve como arma para que un personaje la equipe y haga mas dano
 */
public class Arma extends Objeto {
    private final int danioBase;

    /**
     * crea un arma nueva con su nombre, peso y el dano que pega
     *
     * @param nombre    como se llama el arma
     * @param peso      cuanto pesa en el inventario
     * @param danioBase dano base que aporta el arma
     */
    public Arma(String nombre, int peso, int danioBase) {
        super(nombre, peso);
        this.danioBase = danioBase;
    }

    /**
     * te devuelve el dano base del arma
     *
     * @return puntos de dano del arma
     */
    public int getDanioBase() {
        return danioBase;
    }

    /**
     * hace que el personaje se equipe esta arma cuando la usa
     *
     * @param personaje el personaje que se va a equipar el arma
     */
    @Override
    public void usar(Personaje personaje) {
        personaje.equiparArma(this);
    }
}