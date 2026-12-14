package ies.puesto.talleres.service;

import ies.puesto.talleres.model.DatosTaller;
import ies.puesto.talleres.model.Taller;

import java.util.List;
import java.util.Optional;

/**
 * Documenta las operaciones de la api que se pueden realizar sobre los talleres.
 * ITallerService
 */

public interface ITallerService {
    /**
     * Listar todos los talleres
     * @return lista con todos los talleres
     */
    List<Taller> listar();

    /**
     * Busca el taller por su id
     * @param id id del taller
     * @return el taller con dicho id
     */
    Optional<Taller> buscarPorId(long id);

    /**
     * Crea un nuevo taller
     * @param datos datos del taller nuevo
     * @return el id del taller nuevo
     */
    Taller crear(DatosTaller datos);

    /**
     * Actualiza los datos de un taller existente
     * @param id id del taller
     * @param datos datos del taller
     * @return
     */
    Optional<Taller> actualizar(long id, DatosTaller datos);

    /**
     * Elimina un taller por su id
     * @param id id del taller
     * @return true/false
     */
    boolean eliminar(long id);

    /**
     * Busca un taller por su nombre
     * @param texto nombre del taller
     * @return lista con dicho taller
     */
    List<Taller> buscarPorNombre(String texto);

    /**
     * Busca un taller por su categoria y duracion
     * @param categoria categoria del taller
     * @param maxMinutos maximo de tiempo que dura
     * @return lista con el taller que encuentre
     */
    List<Taller> buscarPorCategoriaYDuracion(String categoria, int maxMinutos);

    /**
     * Busca el taller mas barato para un grupo
     * @param participantes participantes del grupo
     * @param maxMinutos tiempo maximo que dura
     * @return
     */
    Optional<Taller> buscarMasBaratoParaGrupo(int participantes, int maxMinutos);
}
