package org.juego.modelo.entidades;

/**
 * personaje que ataca usando magia gastando mana y pega segun su poder magico y nivel
 */
public class Mago extends Personaje {
    private static final int COSTO_MANA = 10;
    private final int poderMagico;
    private int mana;

    /**
     * crea un mago nuevo con sus stats base, capacidad de inventario, poder magico y mana inicial
     *
     * @param nombre              como se llama el mago
     * @param vidaMaxima          tope de vida que aguanta
     * @param nivel               nivel con el que empieza
     * @param capacidadInventario peso maximo que puede cargar en su inventario
     * @param poderMagico         puntos de poder magico del mago
     * @param mana                cantidad de mana con la que arranca
     */
    public Mago(String nombre, int vidaMaxima, int nivel, int capacidadInventario,
                int poderMagico, int mana) {
        super(nombre, vidaMaxima, nivel, capacidadInventario);
        this.poderMagico = poderMagico;
        this.mana = mana;
    }

    /**
     * gasta mana y calcula el dano sumando el doble de su poder magico mas el nivel, o devuelve cero si no le alcanza el mana
     *
     * @return puntos de dano magico que hace al atacar, o cero si ya no tiene suficiente mana
     */
    @Override
    public int calcularAtaque() {
        if (mana < COSTO_MANA) {
            return 0;
        }
        mana -= COSTO_MANA;
        return 2 * poderMagico + getNivel();
    }
}