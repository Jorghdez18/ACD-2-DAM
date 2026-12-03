package ies.puesto.juegos.service;

import ies.puesto.juegos.mapper.JuegoDominioMapper;
import ies.puesto.juegos.model.DatosJuego;
import ies.puesto.juegos.model.Juego;
import ies.puesto.juegos.repository.JuegoJdbcRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service("juegoServiceJdbc")
public class JuegoService implements IJuegoService {

    private final JuegoJdbcRepository repository;

    public JuegoService(JuegoJdbcRepository repository) {
        this.repository = repository;
    }


    @Override
    public Optional<Juego> buscarPorId(long id) {
        return repository.buscarPorId(id);
    }

    @Override
    public Juego insertar(DatosJuego datos) {
        long id = repository.insertar(datos);
        return JuegoDominioMapper.aJuego(id, datos);
    }

    @Override
    public boolean eliminar(long id) {
       return repository.eliminar(id);
    }

    @Override
    public List<Juego> buscarPorCategoriaYPrecio(String categoria, int precioMaximoCentimos) {
        return repository.buscarPorCategoriaYPrecio(categoria, precioMaximoCentimos );
    }

    @Override
    public Optional<Juego> buscarMasBaratoParaGrupo(int jugadores, int maxMinutos) {
        return repository.buscarMasBaratoParaGrupo(jugadores, maxMinutos);
    }
}
