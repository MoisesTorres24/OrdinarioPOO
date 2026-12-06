package org.juego;

import java.util.ArrayList;
import java.util.List;

import org.juego.modelo.entidades.*;
import org.juego.modelo.mundo.*;

public class Main {
    static void main(String[] args) {

        // creamos a los tres personajes principales con sus stats y limites de inventario
        Guerrero guerrero = new Guerrero("Bruno", 5, 1, 4, 5);
        Mago mago = new Mago("Luna", 25, 1, 4, 4, 40);
        Arquero arquero = new Arquero("Ariel", 20, 1, 4, 5, 5);

        // creamos armas y pociones, las metemos a sus inventarios y equipamos el hacha
        Arma hacha = new Arma("Hacha", 4, 2);
        Pocion pocionMago = new Pocion("Poción de Luna", 1, 8);
        Pocion pocionArquero = new Pocion("Poción de Ariel", 1, 5);
        guerrero.getInventario().agregar(hacha);
        hacha.usar(guerrero);
        mago.getInventario().agregar(pocionMago);
        arquero.getInventario().agregar(pocionArquero);

        // intentamos meter una pocion extra a bruno para probar que no deje pasarse del peso maximo
        try {
            Pocion pocionExtra = new Pocion("Poción extra", 1, 5);
            guerrero.getInventario().agregar(pocionExtra);
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }
        System.out.println();

        // armamos el equipo con los tres personajes
        Equipo equipo = new Equipo();
        equipo.agregarMiembro(guerrero);
        equipo.agregarMiembro(mago);
        equipo.agregarMiembro(arquero);

        // probamos meter a un cuarto personaje para verificar que lance la excepcion de equipo lleno
        try {
            Guerrero cuartoMiembro = new Guerrero("Iván", 10, 1, 4, 2);
            equipo.agregarMiembro(cuartoMiembro);
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }
        System.out.println();

        // creamos a los enemigos y preparamos la mazmorra para empezar el combate
        Orco orco = new Orco("Orco", 27, 1);
        Dragon dragon = new Dragon("Dragón", 18, 1);
        List<Enemigo> enemigos = new ArrayList<>();
        enemigos.add(orco);
        enemigos.add(dragon);
        Mazmorra mazmorra = new Mazmorra(equipo, enemigos);

        // jugamos la primera ronda, curamos a luna y revisamos que paso con bruno y sus cosas
        System.out.println("Primera ronda");
        mazmorra.ejecutarRonda();
        System.out.println("Vida de Luna antes de la poción: " + mago.getVidaActual());
        pocionMago.usar(mago);
        System.out.println("Vida después de usarla: " + mago.getVidaActual());
        System.out.println("Inventario de Bruno al morir: " + guerrero.getInventario());
        for (Objeto objeto : mazmorra.getObjetosEnSuelo()) {
            System.out.println("Objeto en el suelo: " + objeto.getNombre());
        }
        System.out.println();

        // seguimos corriendo rondas hasta que se acabe la pelea en la mazmorra
        while (!mazmorra.haTerminado()) {
            mazmorra.ejecutarRonda();
        }

        // verificamos que el equipo anterior se disolvio y metemos a los sobrevivientes en uno nuevo
        System.out.println("Miembros del equipo disuelto: " + equipo.obtenerMiembros().size());
        Equipo nuevo = new Equipo();
        nuevo.agregarMiembro(mago);
        nuevo.agregarMiembro(arquero);
        for (Personaje personaje : nuevo.obtenerMiembros()) {
            System.out.println(personaje.getNombre() + " entra al nuevo equipo con "
                    + personaje.getVidaActual() + " de vida.");
        }
        System.out.println();

        // imprimimos todo el historial de golpes que pasaron durante la pelea
        System.out.println("Historial de combate");
        for (RegistroCombate registro : mazmorra.getHistorial()) {
            System.out.println(registro.atacante() + " atacó a " + registro.objetivo()
                    + " e hizo " + registro.danio() + " de daño.");
        }
    }
}