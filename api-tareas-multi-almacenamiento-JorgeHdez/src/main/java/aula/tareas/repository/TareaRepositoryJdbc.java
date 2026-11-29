package aula.tareas.repository;

import aula.tareas.modelo.Tarea;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

@Repository
@Qualifier("tareaRepositoryJdbc")
public class TareaRepositoryJdbc implements ITareaRepository {
    private final JdbcTemplate jdbc;

    public TareaRepositoryJdbc(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }
    private final RowMapper<Tarea> rowMapper = (rs, rowNum) ->
            new Tarea(rs.getLong("id"), rs.getString("titulo"));

    @Override
    public List<Tarea> findAll() {
        String sql = "SELECT id, titulo FROM tareas_jdbc";
        return jdbc.query(sql, rowMapper);
    }

    @Override
    public Optional<Tarea> findById(long id) {
        String sql = "SELECT id, titulo FROM tareas_jdbc WHERE id = ?";
        List<Tarea> resultados = jdbc.query(sql, rowMapper, id);

        if (resultados.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(resultados.get(0));
    }

    @Override
    public Tarea create(Tarea tarea) {
        String sql = "INSERT INTO tareas_jdbc(titulo) VALUES (?)";
        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbc.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, tarea.nombre());
            return ps;
        }, keyHolder);

        long nuevoId = keyHolder.getKey().longValue();
        return new Tarea(nuevoId, tarea.nombre());
    }

    @Override
    public Optional<Tarea> update(Tarea tarea) {
        String sql = "UPDATE tareas_jdbc SET titulo = ? WHERE id = ?";
        int filasAfectadas = jdbc.update(sql, tarea.nombre(), tarea.identificador());

        if (filasAfectadas == 0) {
            return Optional.empty();
        }
        return Optional.of(tarea);
    }

    @Override
    public boolean delete(long id) {
        String sql = "DELETE FROM tareas_jdbc WHERE id = ?";
        int filasBorradas = jdbc.update(sql, id);
        return filasBorradas > 0;
    }
}

