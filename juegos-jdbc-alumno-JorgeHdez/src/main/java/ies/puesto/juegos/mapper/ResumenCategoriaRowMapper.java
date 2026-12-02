package ies.puesto.juegos.mapper;

import ies.puesto.juegos.model.ResumenCategoria;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ResumenCategoriaRowMapper {
    public ResumenCategoria mapRow(ResultSet rs) throws SQLException {
        return new ResumenCategoria(rs.getString("categoria"), rs.getLong("total_juegos"));
    }
}

