package ies.puesto.juegos.controller;

import ies.puesto.juegos.controller.api.JuegoRequest;
import ies.puesto.juegos.controller.api.JuegoResponse;
import ies.puesto.juegos.controller.api.ResumenCategoriaResponse;
import ies.puesto.juegos.mapper.JuegoApiMapper;
import ies.puesto.juegos.model.DatosJuego;
import ies.puesto.juegos.model.Juego;
import ies.puesto.juegos.service.IJuegoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/jdbc/juegos")
@Tag(name = "Juegos Jdbc")
public class JuegoJdbcController {

    private final IJuegoService servicio;

    public JuegoJdbcController(@Qualifier("juegoServiceJdbc") IJuegoService servicio) {
        this.servicio = servicio;
    }


    @GetMapping
    @Operation(summary = "Listar juegos")
    @ApiResponse(responseCode = "200", description = "Lista de juegos")
    public List<JuegoResponse> listar() {
        return servicio.listar().stream().map(JuegoApiMapper::toApi).toList();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar juego")
    @ApiResponse(responseCode = "200", description = "Juego encontrada")
    @ApiResponse(responseCode = "404", description = "Juego no encontrada")
    public ResponseEntity<?> buscarPorId(long id) {
        Juego juego = servicio.buscarPorId(id).orElse(null);
        return ResponseEntity.ok(JuegoApiMapper.toApi(juego));
    }


    @PostMapping
    @Operation(summary = "crear tarea")
    @ApiResponse(responseCode = "201", description = "Juego creado")
    @ApiResponse(responseCode = "400", description = "id inválido")
    public ResponseEntity<JuegoResponse> crear(JuegoRequest request) {
       throw new IllegalArgumentException();
    }


    public ResponseEntity<?> actualizar(long id,JuegoRequest request) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }


    public ResponseEntity<?> eliminar(long id) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }


    public List<JuegoResponse> buscarPorNombre(String texto) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }


    public List<JuegoResponse> buscarPorPrecioYDuracion(int desde,int hasta,int maxMinutos) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

  
    public List<JuegoResponse> buscarParaGrupo(int jugadores) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }


    public ResponseEntity<?> buscarMasCortoDeCategoria(String categoria) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @GetMapping("/busquedas/resumen-categorias")
    public List<ResumenCategoriaResponse> buscarCategoriasConMinimoDeJuegos(int minimo) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }
}
