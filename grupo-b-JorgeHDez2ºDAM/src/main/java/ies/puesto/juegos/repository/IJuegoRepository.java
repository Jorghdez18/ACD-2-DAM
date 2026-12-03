package ies.puesto.juegos.repository;

import ies.puesto.juegos.model.DatosJuego;
import ies.puesto.juegos.model.Juego;

import java.util.List;
import java.util.Optional;

public interface IJuegoRepository {
    /**
     * Busca un juego por su id
     * @param id id del juego
     * @return id
     */
    Optional<Juego> buscarPorId(long id);

    /**
     * Inserta los datos de un Juego
     * @param datos del juego
     * @return id
     */
    long insertar(DatosJuego datos);

    /**
     * Elimina un juego por su id
     * @param id id del juegi
     * @return false/true
     */
    boolean eliminar(long id);

    /**
     * Busca un juego por su categoria y precio
     * @param categoria categoria del juego
     * @param precioMaximoCentimos precio maximo en centimos del juego
     * @return Lista con los juegos encontrado
     */
    List<Juego> buscarPorCategoriaYPrecio(String categoria, int precioMaximoCentimos);

    /**
     * Busca los juegos mas baratos par un grupo
     * @param jugadores jugadores del juego
     * @param maxMinutos maximo de minutos
     * @return optional
     */
    Optional<Juego> buscarMasBaratoParaGrupo(int jugadores, int maxMinutos);
}
