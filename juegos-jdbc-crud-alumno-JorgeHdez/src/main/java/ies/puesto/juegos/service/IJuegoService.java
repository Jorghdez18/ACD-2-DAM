package ies.puesto.juegos.service;

import ies.puesto.juegos.model.DatosJuego;
import ies.puesto.juegos.model.Juego;

import java.util.List;
import java.util.Optional;

/**
 * Interfaz IJuegoService
 */
public interface IJuegoService {

    /**
     * Lista todos los juegos
     * @return lista de juegos
     */
    List<Juego> listar();

    /**
     * Busca un juego por su identificador
     * @param id identificador del juego
     * @return Optional con el juego si existe
     */
    Optional<Juego> buscarPorId(long id);

    /**
     * Crea un nuevo juego
     * @param datos datos del juego a crear
     * @return juego creado
     */
    Juego crear(DatosJuego datos);

    /**
     * Actualiza un juego existente
     * @param id identificador del juego
     * @param datos nuevos datos del juego
     * @return Optional con el juego actualizado si existe
     */
    Optional<Juego> actualizar(long id, DatosJuego datos);

    /**
     * Elimina un juego por su identificador
     * @param id identificador del juego
     * @return true si se ha eliminado, false en caso contrario
     */
    boolean eliminar(long id);

    /**
     * Busca juegos cuyo nombre contenga el texto indicado
     * @param texto texto a buscar en el nombre
     * @return lista de juegos encontrados
     */
    List<Juego> buscarPorNombre(String texto);

    /**
     * Busca juegos por categoría y duración máxima
     * @param categoria categoría del juego
     * @param maxMinutos duración máxima en minutos
     * @return lista de juegos encontrados
     */
    List<Juego> buscarPorCategoriaYDuracion(String categoria, int maxMinutos);

    /**
     * Busca el juego más barato válido para un grupo y duración máxima
     * @param jugadores número de jugadores del grupo
     * @param maxMinutos duración máxima en minutos
     * @return Optional con el juego más barato si existe
     */
    Optional<Juego> buscarMasBaratoParaGrupo(int jugadores, int maxMinutos);
}
