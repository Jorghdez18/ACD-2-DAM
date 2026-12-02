package ies.puesto.juegos.controller.api;

/**
 * Clase ResumenCategoriaResponse
 * @param categoria del juego
 * @param cantidad del juego
 */
public record ResumenCategoriaResponse(
        String categoria,
        long cantidad) {
}
