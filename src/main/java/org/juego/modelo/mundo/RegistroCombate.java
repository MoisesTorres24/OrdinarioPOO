package org.juego.modelo.mundo;

/**
 * guarda los datos de un ataque que paso en el combate con quien pego, quien recibio y cuanto dano hizo
 *
 * @param atacante nombre del que hizo el ataque
 * @param objetivo nombre del que recibio el golpe
 * @param danio    puntos de dano que se hicieron en ese ataque
 */
public record RegistroCombate(String atacante, String objetivo, int danio) {
}