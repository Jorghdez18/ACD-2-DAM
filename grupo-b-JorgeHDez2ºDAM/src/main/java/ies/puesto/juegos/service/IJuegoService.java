package ies.puesto.juegos.service;

import ies.puesto.juegos.model.DatosJuego;
import ies.puesto.juegos.model.Juego;

import java.util.List;
import java.util.Optional;

public interface IJuegoService {

    /**
     * Busca un juego por su id
     * @param id id del juego
     * @return optional del juego
     */
    Optional<Juego> buscarPorId(long id);

    /**
     * Inserta los datos de un juego
     * @param datos datos del juego
     * @return juego insertado
     */
    Juego insertar(DatosJuego datos);

    /**
     * Elimina un juego por su id
     * @param id id del juego
     * @return false/true
     */
    boolean eliminar(long id);

    /**
     * Busca juegos por su categorua y precio
     * @param categoria categoria del juego
     * @param precioMaximoCentimos precio maximo en centimos del juego
     * @return lista con los juegos encontrados
     */
    List<Juego> buscarPorCategoriaYPrecio(String categoria, int precioMaximoCentimos);

    /**
     * Busca juegos mas baratos de un grupo
     * @param jugadores jugadores del juego
     * @param maxMinutos maximo de minutos del juegoi
     * @return optional
     */
    Optional<Juego> buscarMasBaratoParaGrupo(int jugadores, int maxMinutos);
}
