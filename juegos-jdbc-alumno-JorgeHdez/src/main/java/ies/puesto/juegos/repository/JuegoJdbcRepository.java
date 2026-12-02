package ies.puesto.juegos.repository;

import ies.puesto.juegos.mapper.JuegoEntityMapper;
import ies.puesto.juegos.mapper.JuegoRowMapper;
import ies.puesto.juegos.mapper.ResumenCategoriaRowMapper;
import ies.puesto.juegos.model.Juego;
import ies.puesto.juegos.model.NuevoJuego;
import ies.puesto.juegos.model.ResumenCategoria;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.List;
import java.util.Optional;

public class JuegoJdbcRepository implements JuegoRepository {

    private final JdbcTemplate jdbc;
    private final JuegoRowMapper rowMapper = new JuegoRowMapper();

    public JuegoJdbcRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public List<Juego> listar() {
       // return jdbc.query("SELECT * FROM juegos ORDER BY id", rowMapper)
         //       .stream()
           //     .map(JuegoEntityMapper::toDomain)
             //   .toList();
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @Override
    public Optional<Juego> buscarPorId(long id) {
       // return jdbc.query("SELECT * FROM juegos WHERE id = ?", rowMapper, id).stream()
         //       .findFirst()
           //     .map(JuegoEntityMapper::toDomain);
        throw new UnsupportedOperationException("Pendiente de implementar");

    }

    @Override
    public Juego crear(NuevoJuego juego) {
        Long id = jdbc.queryForObject("""
                INSERT INTO juegos (nombre, categoria, precio_centimos, min_jugadores, max_jugadores, duracion_minutos)
                VALUES (?, ?, ?, ?, ?, ?) RETURNING id""", Long.class,
                juego.titulo(), juego.genero(), juego.costeEnCentimos(),
                juego.jugadoresMinimos(), juego.jugadoresMaximos(), juego.minutosDePartida());
        return new Juego(id, juego.titulo(), juego.genero(), juego.costeEnCentimos(),
                juego.jugadoresMinimos(), juego.jugadoresMaximos(), juego.minutosDePartida());
    }

    @Override
    public boolean actualizar(Juego juego) {
        return jdbc.update("""
                UPDATE juegos SET nombre = ?, categoria = ?, precio_centimos = ?,
                min_jugadores = ?, max_jugadores = ?, duracion_minutos = ? WHERE id = ?""",
                juego.getTitulo(), juego.getGenero(), juego.getCosteEnCentimos(), juego.getJugadoresMinimos(),
                juego.getJugadoresMaximos(), juego.getMinutosDePartida(), juego.getIdentificador()) == 1;
    }

    @Override
    public boolean eliminar(long id) {
        return jdbc.update("DELETE FROM juegos WHERE id = ?", id) == 1;    }

    @Override
    public List<Juego> buscarPorNombre(String texto) {
      //  return jdbc.query("SELECT * FROM juegos WHERE nombre LIKE '%' || ? || '%' ORDER BY nombre, id",
        //                rowMapper, texto).stream()
          //      .map(JuegoEntityMapper::toDomain)
            //    .toList();

        throw new IllegalArgumentException();
    }

    @Override
    public List<Juego> buscarPorPrecioYDuracion(int desde, int hasta, int maxMinutos) {
       // return jdbc.query("""
         //       SELECT * FROM juegos WHERE precio_centimos BETWEEN ? AND ? AND duracion_minutos <= ?
           //     ORDER BY precio_centimos, id""", rowMapper, desde, hasta, maxMinutos).stream()
             //   .map(JuegoEntityMapper::toDomain)
               // .toList();
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @Override
    public List<Juego> buscarParaGrupo(int jugadores) {
       // return jdbc.query("""
         //       SELECT * FROM juegos WHERE ? BETWEEN min_jugadores AND max_jugadores
           //     ORDER BY duracion_minutos, id""", rowMapper, jugadores).stream()
             //   .map(JuegoEntityMapper::toDomain)
               // .toList();

        throw new UnsupportedOperationException("Pendiente de implementar");

    }

    @Override
    public Optional<Juego> buscarMasCortoDeCategoria(String categoria) {
     //   return jdbc.query("SELECT * FROM juegos WHERE categoria = ? ORDER BY duracion_minutos, id LIMIT 1",
       //                 rowMapper, categoria).stream()
         //       .findFirst()
           //     .map(JuegoEntityMapper::toDomain);
        throw new IllegalArgumentException();
    }

    @Override
    public List<ResumenCategoria> buscarCategoriasConMinimoDeJuegos(int minimo) {
        //return jdbc.query("""
          //      SELECT categoria, COUNT(*) AS total_juegos FROM juegos
            //    GROUP BY categoria HAVING COUNT(*) >= ?
              //  ORDER BY total_juegos DESC, categoria""", new ResumenCategoriaRowMapper(), minimo);
        throw new IllegalArgumentException();
    }
}
