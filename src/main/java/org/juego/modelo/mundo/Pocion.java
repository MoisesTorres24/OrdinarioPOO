package org.juego.modelo.mundo;

import org.juego.modelo.entidades.Personaje;

/**
 * objeto consumible que le sube la vida a un personaje y se gasta al usarlo
 */
public class Pocion extends Objeto {
    private final int vidaRestaurada;

    /**
     * crea una pocion nueva con su nombre, peso y los puntos de vida que cura
     *
     * @param nombre         como se llama la pocion
     * @param peso           cuanto pesa en el inventario
     * @param vidaRestaurada puntos de vida que recupera al tomarla
     */
    public Pocion(String nombre, int peso, int vidaRestaurada) {
        super(nombre, peso);
        this.vidaRestaurada = vidaRestaurada;
    }

    /**
     * revisa que el personaje este vivo, le quita la pocion del inventario y si la tenia le sube la vida
     *
     * @param personaje el personaje que se va a tomar la pocion
     */
    @Override
    public void usar(Personaje personaje) {
        if (!personaje.estaVivo()) {
            return;
        }
        boolean consumida = personaje.getInventario().quitar(this);
        if (consumida) {
            personaje.curar(vidaRestaurada);
        }
    }
}