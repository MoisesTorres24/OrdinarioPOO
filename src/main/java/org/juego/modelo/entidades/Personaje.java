package org.juego.modelo.entidades;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.juego.modelo.mundo.Arma;
import org.juego.modelo.mundo.Equipo;
import org.juego.modelo.mundo.Inventario;
import org.juego.modelo.mundo.Objeto;

/**
 * clase base para los personajes que si pueden cargar cosas, usar armas y estar en un equipo
 */
public abstract class Personaje extends Combatiente {
    private Inventario inventario;
    private Arma armaEquipada;
    private Equipo equipoActual;

    /**
     * arma un personaje nuevo y le crea su inventario con el limite que le pases
     *
     * @param nombre              como se llama el personaje
     * @param vidaMaxima          tope de vida que puede tener
     * @param nivel               nivel con el que arranca
     * @param capacidadInventario cuantas cosas le caben en la mochila
     */
    protected Personaje(String nombre, int vidaMaxima, int nivel, int capacidadInventario) {
        super(nombre, vidaMaxima, nivel);
        inventario = new Inventario(capacidadInventario);
    }

    /**
     * te da el inventario del personaje
     *
     * @return su inventario
     */
    public Inventario getInventario() {
        return inventario;
    }

    /**
     * te dice en que equipo anda metido ahorita
     *
     * @return el equipo actual
     */
    public Equipo getEquipoActual() {
        return equipoActual;
    }

    /**
     * le pone un arma en la mano al personaje
     *
     * @param arma el arma que va a usar
     */
    public void equiparArma(Arma arma) {
        armaEquipada = arma;
    }

    /**
     * le sube la vida si todavia esta vivo y sin pasarse de su vida maxima
     *
     * @param cantidad cuantos puntos de vida va a recuperar
     */
    public void curar(int cantidad) {
        if (cantidad > 0 && estaVivo()) {
            int vidaFaltante = getVidaMaxima() - getVidaActual();
            if (cantidad >= vidaFaltante) {
                setVidaActual(getVidaMaxima());
            } else {
                setVidaActual(getVidaActual() + cantidad);
            }
        }
    }

    /**
     * mete al personaje en un equipo
     *
     * @param equipo el equipo al que se va a unir
     */
    public void asignarEquipo(Equipo equipo) {
        equipoActual = equipo;
    }

    /**
     * vacia todo el inventario, le quita el arma y te regresa las cosas que traia
     *
     * @return lista con todo lo que tenia guardado antes de borrarlo
     */
    public List<Objeto> destruirInventario() {
        if (inventario == null) {
            return Collections.emptyList();
        }

        List<Objeto> objetos = new ArrayList<>(inventario.listarContenido());
        for (Objeto objeto : objetos) {
            inventario.quitar(objeto);
        }
        inventario = null;
        armaEquipada = null;
        return objetos;
    }


    @Override
    public int atacar(Combatiente objetivo, int bonus) {
        if (bonus < 0) {
            return 0;
        }

        if (armaEquipada != null) {
            bonus += armaEquipada.getDanioBase();
        }

        return super.atacar(objetivo, bonus);
    }
}