package ies.puesto.juegos.mapper;

import ies.puesto.juegos.model.Juego;
import ies.puesto.juegos.repository.entity.JuegoEntity;


/**
 * Clase JuegoEntityMapper
 */
public class JuegoEntityMapper {

    private JuegoEntityMapper() {}

    public static Juego toDomain(JuegoEntity entity) {
        return new Juego(entity.getIdFila(),
                entity.getNombreFila(),
                entity.getCategoriaFila(),
                entity.getPrecioFila(),
                entity.getMinJugadoresFila(),
                entity.getMaxJugadoresFila(),
                entity.getDuracionFila());
    }
}
