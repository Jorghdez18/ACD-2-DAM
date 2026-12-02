package ies.puesto.juegos.controller.api;

/**
 * Clase JuegoResponse
 * @param id del juego
 * @param nombre del juego
 * @param categoria del juego
 * @param precioCentimos del juego
 * @param minJugadores del juego
 * @param maxJugadores del juego
 * @param duracionMinutos del juego
 */
public record JuegoResponse(
        long id,
        String nombre,
        String categoria,
        int precioCentimos,
        int minJugadores,
        int maxJugadores,
        int duracionMinutos) {
}
