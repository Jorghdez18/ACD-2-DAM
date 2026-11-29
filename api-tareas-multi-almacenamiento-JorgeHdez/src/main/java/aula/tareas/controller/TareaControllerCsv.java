package aula.tareas.controller;

import aula.tareas.api.TareaRequest;
import aula.tareas.api.TareaResponse;
import aula.tareas.mapper.TareaMapperApi;
import aula.tareas.mapper.TareaMapperCsv;
import aula.tareas.modelo.Tarea;
import aula.tareas.service.ITareaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/csv/tareas")
public class TareaControllerCsv {
    private final ITareaService servicio;
    private final TareaMapperCsv mapper;

    public TareaControllerCsv(@Qualifier("tareaServiceCsv") ITareaService servicio, TareaMapperCsv tareaMapperCsv) {
        this.servicio = servicio;
        this.mapper = tareaMapperCsv;
    }

    @GetMapping
    @Operation(summary = "listar tareas")
    @ApiResponse(responseCode = "200", description = "listar tareas")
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

        return ResponseEntity.ok(TareaMapperApi.toResponse(tarea)); //.ok se asegura que de 200 el codigo al pedir la tarea (extraido de internet preguntar en clase)

    }
    @PostMapping
    @Operation(summary = "Crear tarea")
    @ApiResponse(responseCode = "201", description = "tarea creada")
    @ApiResponse(responseCode = "400", description = "titulo invalido")
    public ResponseEntity<TareaResponse> crear(@Valid @RequestBody TareaRequest request) {
        Tarea creada = servicio.crear(request);
        return ResponseEntity.ok(TareaMapperApi.toResponse(creada));

    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar tarea")
    @ApiResponse(responseCode = "200", description = "tarea actualizada")
    @ApiResponse(responseCode = "400", description = "tituo invalido")
    @ApiResponse(responseCode = "404", description = "tarea no encontrada")
    public ResponseEntity<TareaResponse> actualizar(@PathVariable long id, @Valid @RequestBody TareaRequest request) {
        Tarea actualizada = servicio.actualizar(id, request).orElse(null);

        if (actualizada == null) {
            throw new IllegalArgumentException();
        }

        return ResponseEntity.ok(TareaMapperApi.toResponse(actualizada));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "eliminar tarea")
    @ApiResponse(responseCode = "204", description = "tarea eliminada")
    @ApiResponse(responseCode = "404", description = "tarea no encontrada")
    public ResponseEntity<Void> eliminar( @PathVariable long id) {
        boolean eliminada = servicio.eliminar(id);

        if (!eliminada) {
            throw new IllegalArgumentException();
        }

        return ResponseEntity.ok().build();
    }
}
