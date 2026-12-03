package ies.puesto.juegos.mapper;

import ies.puesto.juegos.entity.JuegoEntity;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public final class JuegoRowMapper implements RowMapper<JuegoEntity> {
    @Override
    public JuegoEntity mapRow(ResultSet rs, int rowNum) throws SQLException {
        return new JuegoEntity(rs.getLong("idFila"), rs.getString("nombreFila"), rs.getString("categoriaFila"), rs.getInt("precioFila"),
                rs.getInt("minJugadoresFila"), rs.getInt("maxJugadoresFila"),  rs.getInt("duracionFila"));
    }

}
