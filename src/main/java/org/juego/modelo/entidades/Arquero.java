package org.juego.modelo.entidades;

/**
 * personaje que ataca a distancia usando flechas y hace dano segun su punteria y nivel
 */
public class Arquero extends Personaje {
    private static final int CONSUMO_FLECHA = 1;
    private final int punteria;
    private int flechas;

    /**
     * crea un arquero nuevo con sus stats base, capacidad de inventario, punteria y flechas iniciales
     *
     * @param nombre              como se llama el arquero
     * @param vidaMaxima          tope de vida que aguanta
     * @param nivel               nivel con el que empieza
     * @param capacidadInventario peso maximo que puede cargar en su inventario
     * @param punteria            puntos de punteria del arquero
     * @param flechas             cantidad de flechas con las que arranca
     */
    public Arquero(String nombre, int vidaMaxima, int nivel, int capacidadInventario,
                   int punteria, int flechas) {
        super(nombre, vidaMaxima, nivel, capacidadInventario);
        this.punteria = punteria;
        this.flechas = flechas;
    }

    /**
     * gasta una flecha y calcula el dano sumando su punteria mas el nivel, o devuelve cero si ya no tiene flechas
     *
     * @return puntos de dano que hace al disparar, o cero si se quedo sin flechas
     */
    @Override
    public int calcularAtaque() {
        if (flechas < CONSUMO_FLECHA) {
            return 0;
        }
        flechas -= CONSUMO_FLECHA;
        return punteria + getNivel();
    }
}