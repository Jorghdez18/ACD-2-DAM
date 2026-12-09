package ies.puesto.juegos.repository;

import ies.puesto.juegos.mapper.JuegoEntityMapper;
import ies.puesto.juegos.mapper.JuegoRowMapper;
import ies.puesto.juegos.model.DatosJuego;
import ies.puesto.juegos.model.Juego;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository("juegoJdbcRepository")
public class JuegoJdbcRepository implements IJuegoRepository {

    private final JdbcTemplate jdbc;

    private final JuegoRowMapper rowMapper;

    public JuegoJdbcRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
        this.rowMapper = new JuegoRowMapper();
    }

    @Override
    public List<Juego> listar() {
        String sql = "select id, nombre, categoria, precio_centimos, min_jugadores," +
                "max_jugadores, duracion_minutos from juegos ORDER BY id ASC";


        return jdbc.query(sql, rowMapper).stream().map(JuegoEntityMapper::toDomain).toList();
    }

    @Override
    public Optional<Juego> buscarPorId(long id) {
        String sql = "select id, nombre, categoria, precio_centimos, min_jugadores," +
                "max_jugadores, duracion_minutos from juegos where id=?";

        return jdbc.query(sql, rowMapper,id).stream().map(JuegoEntityMapper::toDomain).findFirst();    }

    @Override
    public long crear(DatosJuego datos) {
        String sql = "insert into juegos(nombre, categoria, precio_centimos, min_jugadores, "+
                "max_jugadores, duracion_minutos) values (?,?,?,?,?,?) RETURNING id";

        Long id = jdbc.queryForObject(sql, Long.class, datos.nombreSolicitado(), datos.categoriaSolicitada(),
                datos.precioSolicitado(), datos.minJugadoresSolicitado(), datos.maxJugadoresSolicitado(), datos.duracionSolicitada());

        return id;
    }

    @Override
    public Optional<Juego> actualizar(long id, DatosJuego datos) {
        String sql = "update juegos set nombre = ?, categoria = ?, precio_centimos = ?, " +
                "min_jugadores = ?, max_jugadores = ?, duracion_minutos = ? where id = ?";

        int filas = jdbc.update(sql, datos.nombreSolicitado(), datos.categoriaSolicitada(),
                datos.precioSolicitado(), datos.minJugadoresSolicitado(),
                datos.maxJugadoresSolicitado(), datos.duracionSolicitada(), id);

        if (filas == 0) {
            return Optional.empty();
        }
        return buscarPorId(id);

    }

    @Override
    public boolean eliminar(long id) {
        String sql = "delete from juegos where id= ?";
        return jdbc.update(sql,id) == 1;
    }

    @Override
    public List<Juego> buscarPorNombre(String texto) {
        String sql = "select id, nombre, categoria, precio_centimos, min_jugadores, " +
                "max_jugadores, duracion_minutos from juegos where lower(nombre) like lower(?) ORDER BY id ASC";

        String patron = "%" + texto + "%";
        return jdbc.query(sql, rowMapper, patron).stream().map(JuegoEntityMapper::toDomain).toList();
    }

    @Override
    public List<Juego> buscarPorCategoriaYDuracion(String categoria, int maxMinutos) {
        String sql = "select id, nombre, categoria, precio_centimos, min_jugadores, " +
                "max_jugadores, duracion_minutos from juegos " +
                "where lower(categoria) = lower(?) and duracion_minutos <= ? ORDER BY id ASC";

        return jdbc.query(sql, rowMapper, categoria, maxMinutos)
                .stream()
                .map(JuegoEntityMapper::toDomain)
                .toList();
    }

    @Override
    public Optional<Juego> buscarMasBaratoParaGrupo(int jugadores, int maxMinutos) {
        String sql = "select id, nombre, categoria, precio_centimos, min_jugadores, " +
                "max_jugadores, duracion_minutos from juegos " +
                "where min_jugadores <= ? and max_jugadores >= ? and duracion_minutos <= ? " +
                "ORDER BY precio_centimos ASC, id ASC LIMIT 1";

        return jdbc.query(sql, rowMapper, jugadores, jugadores, maxMinutos)
                .stream()
                .map(JuegoEntityMapper::toDomain)
                .findFirst();
    }
}
