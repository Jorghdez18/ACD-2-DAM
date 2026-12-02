package ies.puesto.juegos.controller.api;

/**
 * Clase Juego Requestr
 * @param nombre del juego
 * @param categoria del juego
 * @param precioCentimos del juego
 * @param minJugadores del juego
 * @param maxJugadores del juego
 * @param duracionMinutos del juego
 */
public record JuegoRequest(
        String nombre,
        String categoria,
        Integer precioCentimos,
        Integer minJugadores,
        Integer maxJugadores,
        Integer duracionMinutos) {
}
