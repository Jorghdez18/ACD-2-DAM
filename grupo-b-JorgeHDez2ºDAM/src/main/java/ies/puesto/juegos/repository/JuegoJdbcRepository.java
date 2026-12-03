package ies.puesto.juegos.repository;

import ies.puesto.juegos.mapper.JuegoEntityMapper;
import ies.puesto.juegos.mapper.JuegoRowMapper;
import ies.puesto.juegos.model.DatosJuego;
import ies.puesto.juegos.model.Juego;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

import static java.util.Arrays.stream;

@Repository("juegoRepository")
public class JuegoJdbcRepository implements IJuegoRepository {

    private final JdbcTemplate jdbc;

    private final JuegoRowMapper juegoRowMapper = new JuegoRowMapper();

    public JuegoJdbcRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public Optional<Juego> buscarPorId(long id) {
        String query = "SELECT nombre, categoria, precio_centimos, min_jugadores, max_jugadores, duracion_minutos FROM juegos WHERE id = ?";
        //jdbc.query(query, id);
       return jdbc.query(query, juegoRowMapper, id).stream().findFirst().map(JuegoEntityMapper::toDomain);


    }

    @Override
    public long insertar(DatosJuego datos) {
       Long id =  jdbc.queryForObject("INSERT INTO juegos(nombre, categoria, precio_centimos, min_jugadores, max_jugadores, duracion_minutos) " +
                       "VALUES (?, ?, ?, ?, ?, ?)",
               Long.class, datos.nombreSolicitado(), datos.categoriaSolicitada(), datos.precioSolicitado(), datos.minJugadoresSolicitado(),
               datos.maxJugadoresSolicitado(), datos.duracionSolicitada());
        return id;
    }

    @Override
    public boolean eliminar(long id) {
        return jdbc.update("DELETE FROM juegos WHERE id = ?", id) == 1;
    }

    @Override
    public List<Juego> buscarPorCategoriaYPrecio(String categoria, int precioMaximoCentimos) {
       // return jdbc.query("SELECT * FROM juegos WHERE categoria = ?, precioMaximoCentimos = ?", RowMapper, categoria, precioMaximoCentimos )
         //       .stream().map(JuegoEntityMapper::toDomain).toList();
        throw new UnsupportedOperationException("Pendiente de implementar");

    }

    @Override
    public Optional<Juego> buscarMasBaratoParaGrupo(int jugadores, int maxMinutos) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }
}
