package ies.puesto.juegos.mapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import ies.puesto.juegos.repository.entity.JuegoEntity;
import org.springframework.jdbc.core.RowMapper;

/**
 * Clase JuegoRowMapper
 */
public class JuegoRowMapper implements RowMapper<JuegoEntity> {
//en este caso esta clase dentro del repositorio en evz de rowMapper puede ser directramente JuegoEntity en vez de sql, rowMapper

    public JuegoEntity mapRow(ResultSet rs, int rowNum) throws SQLException {
        return new JuegoEntity(
                rs.getLong("id"),
                rs.getString("nombre"),
                rs.getString("categoria"),
                rs.getInt("precio_centimos"),
                rs.getInt("min_jugadores"),
                rs.getInt("max_jugadores"),
                rs.getInt("duracion_minutos"));
    }
}
