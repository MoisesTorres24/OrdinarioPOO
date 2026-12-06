package org.juego;

import org.juego.modelo.entidades.Guerrero;
import org.juego.modelo.entidades.Orco;
import org.juego.modelo.mundo.Arma;
import org.juego.modelo.mundo.Equipo;
import org.juego.modelo.mundo.Inventario;
import org.juego.modelo.mundo.Pocion;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class JuegoTest {
    @Test
    void guerreroAtacaAlOrco() {
        // creamos un guerrero y un orco con sus stats iniciales
        Guerrero guerrero = new Guerrero("Bruno", 20, 1, 4, 5);
        Orco orco = new Orco("Orco", 12, 1);

        // el guerrero le pega al orco y guardamos el dano
        int dano = guerrero.atacar(orco);

        // checamos que haga 7 de dano y al orco le queden 5 de vida
        assertEquals(7, dano);
        assertEquals(5, orco.getVidaActual());
    }

    @Test
    void pocionCuraYDesapareceDelInventario() {
        // creamos el guerrero, le guardamos una pocion y le bajamos 5 de vida
        Guerrero guerrero = new Guerrero("Bruno", 20, 1, 4, 5);
        Pocion pocion = new Pocion("Salud", 1, 8);
        guerrero.getInventario().agregar(pocion);
        guerrero.recibirDano(5);

        // se toma la pocion para curarse
        pocion.usar(guerrero);

        // verificamos que recupere su vida al tope y la pocion ya no este en la mochila
        assertEquals(20, guerrero.getVidaActual());
        assertTrue(guerrero.getInventario().listarContenido().isEmpty());
    }

    @Test
    void guardarUnArmaAumentaElPeso() {
        // creamos un inventario con limite de 5 y una espada que pesa 3
        Inventario inventario = new Inventario(5);
        Arma espada = new Arma("Espada", 3, 2);

        // metemos la espada al inventario
        inventario.agregar(espada);

        // revisamos que el peso actual suba a 3 y que la espada este adentro
        assertEquals(3, inventario.obtenerPesoActual());
        assertTrue(inventario.listarContenido().contains(espada));
    }

    @Test
    void personajeCambiaDeEquipo() {
        // creamos al guerrero y dos equipos distintos, metiendolo primero al equipo anterior
        Guerrero guerrero = new Guerrero("Bruno", 20, 1, 4, 5);
        Equipo anterior = new Equipo();
        Equipo nuevo = new Equipo();
        anterior.agregarMiembro(guerrero);

        // lo cambiamos al equipo nuevo
        nuevo.agregarMiembro(guerrero);

        // checamos que salga del anterior, aparezca en el nuevo y tenga actualizado su equipo actual
        assertTrue(anterior.obtenerMiembros().isEmpty());
        assertTrue(nuevo.obtenerMiembros().contains(guerrero));
        assertSame(nuevo, guerrero.getEquipoActual());
    }
}