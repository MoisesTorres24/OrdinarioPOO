package org.juego.modelo.mundo;

import java.util.ArrayList;
import java.util.List;

import org.juego.modelo.entidades.Combatiente;
import org.juego.modelo.entidades.Enemigo;
import org.juego.modelo.entidades.Personaje;

/**
 * controla el combate por rondas entre un equipo de personajes y una lista de enemigos
 */
public class Mazmorra {
    private final Equipo equipo;
    private final List<Enemigo> enemigos;
    private final List<RegistroCombate> historial = new ArrayList<>();
    private final List<Objeto> suelo = new ArrayList<>();
    private boolean terminada;

    /**
     * arma una mazmorra con el equipo que va a entrar, los enemigos y checa si ya empezo terminada
     *
     * @param equipo   el equipo de personajes que va a pelear
     * @param enemigos lista de enemigos que salen en la mazmorra
     */
    public Mazmorra(Equipo equipo, List<Enemigo> enemigos) {
        this.equipo = equipo;
        this.enemigos = List.copyOf(enemigos);
        actualizarFin();
    }

    private Enemigo primerEnemigoVivo() {
        for (Enemigo enemigo : enemigos) {
            if (enemigo.estaVivo()) {
                return enemigo;
            }
        }
        return null;
    }

    private Personaje primerPersonajeVivo(List<Personaje> miembros) {
        for (Personaje personaje : miembros) {
            if (personaje.estaVivo()) {
                return personaje;
            }
        }
        return null;
    }

    private void actualizarFin() {
        if (primerEnemigoVivo() == null || primerPersonajeVivo(equipo.obtenerMiembros()) == null) {
            terminada = true;
            equipo.disolver();
        }
    }

    private void registrarAtaque(Combatiente atacante, Combatiente objetivo) {
        int danio = atacante.atacar(objetivo);
        historial.add(new RegistroCombate(atacante.getNombre(), objetivo.getNombre(), danio));
    }

    /**
     * corre una ronda completa donde primero pegan los personajes vivos, luego responden los enemigos y si un personaje muere tira sus cosas al suelo
     */
    public void ejecutarRonda() {
        if (terminada) {
            return;
        }
        List<Personaje> miembros = equipo.obtenerMiembros();
        for (Personaje personaje : miembros) {
            Enemigo objetivo = primerEnemigoVivo();
            if (objetivo == null) {
                break;
            }
            if (personaje.estaVivo()) {
                registrarAtaque(personaje, objetivo);
            }
        }

        for (Enemigo enemigo : enemigos) {
            Personaje objetivo = primerPersonajeVivo(miembros);
            if (objetivo == null) {
                break;
            }
            if (enemigo.estaVivo()) {
                registrarAtaque(enemigo, objetivo);
                if (!objetivo.estaVivo()) {
                    suelo.addAll(objetivo.destruirInventario());
                }
            }
        }
        actualizarFin();
    }

    /**
     * te dice si la pelea en la mazmorra ya se acabo
     *
     * @return true si ya no quedan vivos en alguno de los dos bandos, false si sigue
     */
    public boolean haTerminado() {
        return terminada;
    }

    /**
     * te devuelve la lista con todos los ataques que han pasado en la mazmorra
     *
     * @return lista inmutable con el historial de combate
     */
    public List<RegistroCombate> getHistorial() {
        return List.copyOf(historial);
    }

    /**
     * te da los objetos que se cayeron al suelo cuando murieron los personajes
     *
     * @return lista inmutable con las cosas tiradas en el suelo
     */
    public List<Objeto> getObjetosEnSuelo() {
        return List.copyOf(suelo);
    }
}