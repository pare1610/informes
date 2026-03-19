package com.proelectricos.informes.controller.MDS_ERP;
import com.proelectricos.informes.model.dto.MDS_ERP.RegistroTiempoDto;
import com.proelectricos.informes.service.MDS_ERP.RegistroTiempoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
/**
 * Controlador REST para operaciones CRUD completas sobre Registro de Tiempo.
 * <p>
 * Base URL: {@code /api/registros-tiempo}
 * <p>
 * Endpoints:
 * <ul>
 *   <li>GET    /api/registros-tiempo          -> lista todos</li>
 *   <li>GET    /api/registros-tiempo/{id}     -> busca por ID</li>
 *   <li>POST   /api/registros-tiempo          -> crea nuevo</li>
 *   <li>PUT    /api/registros-tiempo/{id}     -> actualiza existente</li>
 *   <li>DELETE /api/registros-tiempo/{id}     -> elimina</li>
 * </ul>
 * Delega toda la logica de negocio a {@link RegistroTiempoService}.
 */
@RestController
@RequestMapping("/api/registros-tiempo")
public class RegistroTiempoController {
    private final RegistroTiempoService service;
    public RegistroTiempoController(RegistroTiempoService service) {
        this.service = service;
    }
    /** GET / -> devuelve la lista completa de registros de tiempo. */
    @GetMapping
    public List<RegistroTiempoDto> findAll() {
        return service.findAll();
    }
    /** GET /{id} -> devuelve un registro por su ID (404 si no existe). */
    @GetMapping("/{idReporte}")
    public RegistroTiempoDto findById(@PathVariable String idReporte) {
        return service.findById(idReporte);
    }
    /** POST / -> crea un nuevo registro; responde 201 CREATED. */
    @PostMapping
    public ResponseEntity<RegistroTiempoDto> create(@RequestBody RegistroTiempoDto dto) {
        RegistroTiempoDto created = service.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
    /** PUT /{id} -> actualiza un registro existente. */
    @PutMapping("/{idReporte}")
    public RegistroTiempoDto update(@PathVariable String idReporte, @RequestBody RegistroTiempoDto dto) {
        return service.update(idReporte, dto);
    }
    /** DELETE /{id} -> elimina un registro; responde 204 NO CONTENT. */
    @DeleteMapping("/{idReporte}")
    public ResponseEntity<Void> delete(@PathVariable String idReporte) {
        service.delete(idReporte);
        return ResponseEntity.noContent().build();
    }
}