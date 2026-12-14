package ies.puesto.talleres.controller;

import ies.puesto.talleres.api.TallerRequest;
import ies.puesto.talleres.api.TallerResponse;
import ies.puesto.talleres.mapper.TallerApiMapper;
import ies.puesto.talleres.model.DatosTaller;
import ies.puesto.talleres.model.Taller;
import ies.puesto.talleres.service.ITallerService;
import jakarta.validation.constraints.Min;
import org.springframework.http.HttpStatus;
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

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/talleres")
public class TallerJpaController {

    private final ITallerService servicio;

    public TallerJpaController(ITallerService servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    public List<TallerResponse> listar() {
        List<Taller> talleres = servicio.listar();

        List<TallerResponse> respuestas = new ArrayList<>();
        for (Taller taller : talleres) {
            respuestas.add(TallerApiMapper.toApi(taller));
        }
        return respuestas;

    }

    @GetMapping("/{id}")
    public ResponseEntity<TallerResponse> buscarPorId(@PathVariable("id") @Min(1) long id) {
        Optional<Taller> resultados = servicio.buscarPorId(id);

        if (resultados.isEmpty()){
            return ResponseEntity.notFound().build();
        }

        TallerResponse respuesta = TallerApiMapper.toApi(resultados.get());
        return ResponseEntity.ok(respuesta);
    }

    @PostMapping
    public ResponseEntity<TallerResponse> crear(@RequestBody TallerRequest request) {
        if (request.minParticipantes() > request.maxParticipantes()) {
            return ResponseEntity.badRequest().build();
        }

        DatosTaller datos = TallerApiMapper.toDomain(request);
        Taller nuevo = servicio.crear(datos);
        TallerResponse respuesta = TallerApiMapper.toApi(nuevo);

        return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TallerResponse> actualizar(
            @PathVariable("id") long id,
            @RequestBody TallerRequest request) {
        if (request.minParticipantes() > request.maxParticipantes()) {
            return ResponseEntity.badRequest().build();
        }

        DatosTaller datos = TallerApiMapper.toDomain(request);
        Optional<Taller> actualizado = servicio.actualizar(id, datos);

        if (actualizado.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        TallerResponse respuesta = TallerApiMapper.toApi(actualizado.get());
        return ResponseEntity.ok(respuesta);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<TallerResponse> eliminar(@PathVariable("id") long id) {
        boolean eliminado = servicio.eliminar(id);

        if (!eliminado) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/busquedas/nombre")
    public List<TallerResponse> buscarPorNombre(@RequestParam("texto") String texto) {
        List<Taller> talleres = servicio.buscarPorNombre(texto);

        List<TallerResponse> respuestas = new ArrayList<>();
        for (Taller taller : talleres) {
            respuestas.add(TallerApiMapper.toApi(taller));
        }
        return respuestas;    }

    @GetMapping("/busquedas/categoria-y-duracion")
    public List<TallerResponse> buscarPorCategoriaYDuracion(
            @RequestParam("categoria") String categoria,
            @RequestParam("maxMinutos") int maxMinutos) {
        List<Taller> talleres = servicio.buscarPorCategoriaYDuracion(categoria, maxMinutos);

        List<TallerResponse> respuestas = new ArrayList<>();
        for (Taller taller : talleres) {
            respuestas.add(TallerApiMapper.toApi(taller));
        }
        return respuestas;
    }

    @GetMapping("/busquedas/mas-barato-para-grupo")
    public ResponseEntity<TallerResponse> buscarMasBaratoParaGrupo(
            @RequestParam("participantes") int participantes,
            @RequestParam("maxMinutos") int maxMinutos) {
        Optional<Taller> resultado = servicio.buscarMasBaratoParaGrupo(participantes, maxMinutos);

        if (resultado.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        TallerResponse respuesta = TallerApiMapper.toApi(resultado.get());
        return ResponseEntity.ok(respuesta);
    }
}
