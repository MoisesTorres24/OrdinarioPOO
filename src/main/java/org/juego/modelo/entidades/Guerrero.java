package org.juego.modelo.entidades;

/**
 * personaje enfocado en el ataque fisico que pega mas duro segun su fuerza y nivel
 */
public class Guerrero extends Personaje {
    private final int fuerza;

    /**
     * crea un guerrero nuevo con sus stats base, limite de mochila y su fuerza
     * @param nombre como se llama el guerrero
     * @param vidaMaxima tope de vida que aguanta
     * @param nivel nivel con el que empieza
     * @param capacidadInventario peso maximo que puede cargar en su inventario
     * @param fuerza puntos de fuerza fisica del guerrero
     */
    public Guerrero(String nombre, int vidaMaxima, int nivel, int capacidadInventario,
                    int fuerza) {
        super(nombre, vidaMaxima, nivel, capacidadInventario);
        this.fuerza = fuerza;
    }

    /**
     * calcula el dano base del guerrero sumando su fuerza mas el doble de su nivel
     * @return puntos de dano que hace al atacar
     */
    @Override
    public int calcularAtaque() {
        return fuerza + 2 * getNivel();
    }
}