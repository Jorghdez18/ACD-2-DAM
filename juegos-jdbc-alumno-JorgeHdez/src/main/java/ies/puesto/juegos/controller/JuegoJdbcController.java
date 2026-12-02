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
import jakarta.validation.constraints.Positive;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jdbc/juegos")
@Tag(name = "Juegos Jdbc", description = "Controlador Jdbc de Juegos")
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
    public ResponseEntity<?> buscarPorId(@PathVariable @Positive long id) {
        Juego juego = servicio.buscarPorId(id).orElse(null);
        return ResponseEntity.ok(JuegoApiMapper.toApi(juego));
    }


    @PostMapping
    @Operation(summary = "crear tarea")
    @ApiResponse(responseCode = "201", description = "Juego creado")
    @ApiResponse(responseCode = "400", description = "id inválido")
    public ResponseEntity<JuegoResponse> crear(JuegoRequest request) {
      // JuegoResponse creado = JuegoApiMapper.toApi(servicio.crear(request));
       // return ResponseEntity.ok(creado);
        throw new UnsupportedOperationException("Pendiente de implementar");

    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar tarea")
    @ApiResponse(responseCode = "200", description = "Tarea actualizada")
    @ApiResponse(responseCode = "400", description = "Título inválido")
    @ApiResponse(responseCode = "404", description = "Tarea no encontrada")
    public ResponseEntity<?> actualizar(long id, JuegoRequest request) {
        //Juego juego = servicio.actualizar(id, request).orElse(null);
        //return ResponseEntity.ok(JuegoApiMapper.toApi(juego));
        throw new UnsupportedOperationException("Pendiente de implementar");

    }


    public ResponseEntity<?> eliminar(long id) {
        //Juego juego = servicio.crear(juego);
        //return ResponseEntity.ok(JuegoApiMapper.toApi(juego));
        throw new UnsupportedOperationException("Pendiente de implementar");

    }


    public List<JuegoResponse> buscarPorNombre(String texto) {
        return servicio.buscarPorNombre(texto).stream().map(JuegoApiMapper::toApi).toList();    }


    public List<JuegoResponse> buscarPorPrecioYDuracion(int desde,int hasta,int maxMinutos) {
        return servicio.buscarPorPrecioYDuracion(desde, hasta, maxMinutos).stream().map(JuegoApiMapper::toApi).toList();
    }

  
    public List<JuegoResponse> buscarParaGrupo(int jugadores) {
        return servicio.buscarParaGrupo(jugadores).stream().map(JuegoApiMapper::toApi).toList();
    }


    public ResponseEntity<?> buscarMasCortoDeCategoria(String categoria) {
        //return servicio.buscarMasCortoDeCategoria(categoria).stream().map(JuegoApiMapper::toApi).toList();
                throw new UnsupportedOperationException("Pendiente de implementar");

    }

    @GetMapping("/busquedas/resumen-categorias")
    public List<ResumenCategoriaResponse> buscarCategoriasConMinimoDeJuegos(int minimo) {
        return servicio.buscarCategoriasConMinimoDeJuegos(minimo).stream().map(JuegoApiMapper::toApi).toList();
    }
}
