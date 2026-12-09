package ies.puesto.juegos.controller;

import ies.puesto.juegos.api.JuegoRequest;
import ies.puesto.juegos.api.JuegoResponse;
import ies.puesto.juegos.mapper.JuegoApiMapper;
import ies.puesto.juegos.model.DatosJuego;
import ies.puesto.juegos.model.Juego;
import ies.puesto.juegos.service.IJuegoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/juegos")
@Tag(name = "Juegos JDBC", description = "Catálogo de juegos almacenado en SQLite")
public class JuegoJdbcController {

    private final IJuegoService servicio;

    public JuegoJdbcController(@Qualifier("juegoService") IJuegoService juegoService) {
        this.servicio = juegoService;
    }

    @GetMapping
    @Operation(summary = "Listar juegos")
    @ApiResponse(responseCode = "200", description = "Listado ordenado por ID")
    public List<JuegoResponse> listar() {
        return servicio.listar().stream().map(JuegoApiMapper::toApi).toList();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar un juego por ID")
    @ApiResponse(responseCode = "200", description = "Juego encontrado")
    @ApiResponse(responseCode = "400", description = "ID inválido")
    @ApiResponse(responseCode = "404", description = "Juego no encontrado")
    public ResponseEntity<?> buscarPorId(@PathVariable("id") long id) {
        Optional<Juego> juegoOptional = servicio.buscarPorId(id);
        if (juegoOptional.isEmpty()) {
            return ResponseEntity.of(Optional.empty());
        }
        JuegoResponse juegoResponse = JuegoApiMapper.toApi(juegoOptional.get());
        return ResponseEntity.of(Optional.of(juegoResponse));
    }

    @PostMapping
    @Operation(summary = "Crear un juego")
    @ApiResponse(responseCode = "201", description = "Juego creado")
    @ApiResponse(responseCode = "400", description = "Cuerpo inválido")
    public ResponseEntity<JuegoResponse> crear(@RequestBody JuegoRequest request) {
        DatosJuego juegoDatos = JuegoApiMapper.toDomain(request);
        Juego juego = servicio.crear(juegoDatos);
        JuegoResponse juegoResponse = JuegoApiMapper.toApi(juego);
        return ResponseEntity.status(HttpStatus.CREATED).body(juegoResponse);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar un juego")
    @ApiResponse(responseCode = "200", description = "Juego actualizado")
    @ApiResponse(responseCode = "400", description = "ID o cuerpo inválido")
    @ApiResponse(responseCode = "404", description = "Juego no encontrado")
    public ResponseEntity<?> actualizar(
            @PathVariable("id") long id,
            @RequestBody JuegoRequest request) {
        DatosJuego juegoDatos = JuegoApiMapper.toDomain(request);
        Optional<Juego> juegoOptional = servicio.actualizar(id, juegoDatos);
        if (juegoOptional.isEmpty()) {
            return ResponseEntity.of(Optional.empty());
        }
        JuegoResponse juegoResponse = JuegoApiMapper.toApi(juegoOptional.get());
        return ResponseEntity.of(Optional.of(juegoResponse));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un juego")
    @ApiResponse(responseCode = "204", description = "Juego eliminado")
    @ApiResponse(responseCode = "400", description = "ID inválido")
    @ApiResponse(responseCode = "404", description = "Juego no encontrado")
    public ResponseEntity<?> eliminar(@PathVariable("id") long id) {
        if (servicio.eliminar(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.of(ProblemDetail.forStatus(HttpStatus.NOT_FOUND)).build();
    }

    @GetMapping("/busquedas/nombre")
    @Operation(summary = "Buscar por nombre")
    @ApiResponse(responseCode = "200", description = "Juegos encontrados")
    @ApiResponse(responseCode = "400", description = "Texto inválido")
    public List<JuegoResponse> buscarPorNombre(@RequestParam("texto") String texto) {
        return servicio.buscarPorNombre(texto).stream().map(JuegoApiMapper::toApi).toList();
    }

    @GetMapping("/busquedas/categoria-y-duracion")
    @Operation(summary = "Buscar por categoría y duración máxima")
    @ApiResponse(responseCode = "200", description = "Juegos encontrados")
    @ApiResponse(responseCode = "400", description = "Filtros inválidos")
    public List<JuegoResponse> buscarPorCategoriaYDuracion(
            @RequestParam("categoria") String categoria,
            @RequestParam("maxMinutos") int maxMinutos) {
        return servicio.buscarPorCategoriaYDuracion(categoria, maxMinutos)
                .stream()
                .map(JuegoApiMapper::toApi)
                .toList();
    }

    @GetMapping("/busquedas/mas-barato-para-grupo")
    @Operation(summary = "Buscar el juego más barato para un grupo")
    @ApiResponse(responseCode = "200", description = "Juego encontrado")
    @ApiResponse(responseCode = "400", description = "Filtros inválidos")
    @ApiResponse(responseCode = "404", description = "No hay juegos para esos filtros")
    public ResponseEntity<?> buscarMasBaratoParaGrupo(
            @RequestParam("jugadores") int jugadores,
            @RequestParam("maxMinutos") int maxMinutos) {
        Optional<Juego> juegoOptional = servicio.buscarMasBaratoParaGrupo(jugadores, maxMinutos);
        if (juegoOptional.isEmpty()) {
            return ResponseEntity.of(Optional.empty());
        }
        JuegoResponse juegoResponse = JuegoApiMapper.toApi(juegoOptional.get());
        return ResponseEntity.of(Optional.of(juegoResponse));
    }
}
