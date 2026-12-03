package ies.puesto.juegos.controller;

import ies.puesto.juegos.api.JuegoRequest;
import ies.puesto.juegos.api.JuegoResponse;
import ies.puesto.juegos.mapper.JuegoApiMapper;
import ies.puesto.juegos.model.Juego;
import ies.puesto.juegos.service.IJuegoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/juegos")
@Tag(name="Juegos Controller", description="Recibe las peticiones de los juegos y decide que responder")
public class JuegoJdbcController {

    private final IJuegoService service;

    public JuegoJdbcController(@Qualifier("juegoServiceJdbc") IJuegoService juegoService) {
        service = juegoService;
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca un juego por su id")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Busca exitosa"),
            @ApiResponse(responseCode = "400", description = "Busca fallida"),
            @ApiResponse(responseCode = "404", description = "Id inválido/id no encontrado")
    })
    public JuegoResponse buscarPorId(@PathVariable("id") long id) {
        Juego juego = service.buscarPorId(id).get();
        return ResponseEntity.ok(JuegoApiMapper.toApi(juego)).getBody();
    }

    @PostMapping
    @Operation(summary = "Inserta un juego")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "juego insertado"),
            @ApiResponse(responseCode = "400", description = "juego no insertado"),
    })
    public ResponseEntity<JuegoResponse> insertar(@RequestBody @Valid JuegoRequest request) {
        Juego insertado = service.insertar(JuegoApiMapper.toDomain(request));
       URI location = URI.create("/api/v1/juegos" + insertado.getIdentificador());
       return ResponseEntity.created(location).body(JuegoApiMapper.toApi(insertado));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Elimina un juego")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "juego eliminado"),
            @ApiResponse(responseCode = "400", description = "juego no eliminado"),
            @ApiResponse(responseCode = "404", description = "Id inválido/id no encontrado")
    })
    public ResponseEntity<Void> eliminar(@PathVariable("id") long id) {
        if (service.eliminar(id)) return ResponseEntity.noContent().build();
        return ResponseEntity.of(ProblemDetail.forStatus(HttpStatus.NOT_FOUND)).build();
    }

    public List<JuegoResponse> buscarPorCategoriaYPrecio( @RequestParam("categoria") String categoria,
            @RequestParam("precioMaximoCentimos") int precioMaximoCentimos) {
      //  Juego juego = service.buscarPorCategoriaYPrecio(categoria, precioMaximoCentimos).stream().toList();
        //return ResponseEntity.ok(JuegoApiMapper.toApi(juego)).getBody();
        throw new UnsupportedOperationException("Pendiente de implementar");

    }

    @GetMapping("/busquedas/mas-barato-para-grupo")
    public JuegoResponse buscarMasBaratoParaGrupo(
            @RequestParam("jugadores") int jugadores,
            @RequestParam("maxMinutos") int maxMinutos) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }
}
