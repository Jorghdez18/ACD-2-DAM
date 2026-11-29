package aula.tareas.controller;

import aula.tareas.api.TareaRequest;
import aula.tareas.api.TareaResponse;
import aula.tareas.mapper.TareaMapperApi;
import aula.tareas.modelo.Tarea;
import aula.tareas.service.ITareaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/json/tareas")
@Tag(name = "Tareas Json")
public class TareaControllerJson {
    private final ITareaService servicio;

    public TareaControllerJson(@Qualifier("tareaServiceJson") ITareaService servicio) {
        this.servicio = servicio;
    }

    // TODO: Definir la ruta base /api/json/tareas.

    @GetMapping
    @Operation(summary = "Listar tareas")
    @ApiResponse(responseCode = "200", description = "Lista de tareas")
    public List<TareaResponse> listar() {
        return servicio.listar().stream().map(TareaMapperApi::toResponse).toList();
    }

    @GetMapping("/{id}")
    @Operation(summary = "buscar tarea")
    @ApiResponse(responseCode = "200", description = "tarea encontrada")
    @ApiResponse(responseCode = "404", description = "tarea no encontrada")
    public ResponseEntity<TareaResponse> buscar(@PathVariable long id) {
        Tarea tarea = servicio.buscar(id).orElse(null);

        if (tarea == null) {
            throw new IllegalArgumentException();
        }

        return ResponseEntity.ok(TareaMapperApi.toResponse(tarea));
    }

    @PostMapping
    @Operation(summary = "Crear tarea")
    @ApiResponse(responseCode = "201", description = "tarea creada")
    @ApiResponse(responseCode = "400", description = "titulo invalido")
    public ResponseEntity<TareaResponse> crear(@Valid @RequestBody  TareaRequest request) {
        TareaResponse creada = TareaMapperApi.toResponse(servicio.crear(request));
        return ResponseEntity.ok(creada);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar tarea")
    @ApiResponse(responseCode = "200", description = "Tarea actualizada")
    @ApiResponse(responseCode = "400", description = "Título inválido")
    @ApiResponse(responseCode = "404", description = "Tarea no encontrada")
    public ResponseEntity<TareaResponse> actualizar(@PathVariable long id, @Valid @RequestBody  TareaRequest request) {
        Tarea tarea = servicio.actualizar(id, request).orElse(null);

        if (tarea == null) {
            throw new IllegalArgumentException();
        }

        return ResponseEntity.ok(TareaMapperApi.toResponse(tarea));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "eliminar tarea")
    @ApiResponse(responseCode = "204", description = "tarea eliminada")
    @ApiResponse(responseCode = "404", description = "tarea no encontrada")
    public ResponseEntity<Void> eliminar(@PathVariable long id) {
        boolean eliminada = servicio.eliminar(id);

        if (!eliminada) {
            throw new IllegalArgumentException();
        }

        return ResponseEntity.ok().build();
    }
}
