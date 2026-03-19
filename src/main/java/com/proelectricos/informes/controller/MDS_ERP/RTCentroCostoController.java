package com.proelectricos.informes.controller.MDS_ERP;
import com.proelectricos.informes.model.dto.MDS_ERP.RTCentroCostoDto;
import com.proelectricos.informes.service.MDS_ERP.RTCentroCostoService;
import org.springframework.web.bind.annotation.*;
import java.time.Instant;
import java.util.List;
/**
 * Controlador REST de solo lectura para consultas de centro de costo.
 * <p>
 * Base URL: {@code /api/rt-centro-costo}
 * <p>
 * Endpoints:
 * <ul>
 *   <li>GET /api/rt-centro-costo             -> lista todos (con filtros opcionales)</li>
 *   <li>GET /api/rt-centro-costo/{id}        -> busca por ID</li>
 * </ul>
 * Query params opcionales en GET /:
 * <ul>
 *   <li>{@code centroCosto} - texto parcial del nombre del centro de trabajo</li>
 *   <li>{@code desde}       - fecha/hora inicio (formato ISO-8601, ej: 2026-01-01T00:00:00Z)</li>
 *   <li>{@code hasta}       - fecha/hora fin (formato ISO-8601)</li>
 * </ul>
 * Si no se envian parametros, devuelve todos los registros.
 */
@RestController
@RequestMapping("/api/rt-centro-costo")
public class RTCentroCostoController {
    private final RTCentroCostoService service;
    public RTCentroCostoController(RTCentroCostoService service) {
        this.service = service;
    }
    /**
     * GET / -> Lista registros de centro de costo con filtros opcionales.
     * Si algun filtro tiene valor, delega a findByFilters; si no, trae todo.
     */
    @GetMapping
    public List<RTCentroCostoDto> findAll(
            @RequestParam(required = false) String centroCosto,
            @RequestParam(required = false) Instant desde,
            @RequestParam(required = false) Instant hasta) {
        if (centroCosto != null || desde != null || hasta != null) {
            return service.findByFilters(centroCosto, desde, hasta);
        }
        return service.findAll();
    }
    /** GET /{id} -> devuelve un registro por su ID (404 si no existe). */
    @GetMapping("/{idReporte}")
    public RTCentroCostoDto findById(@PathVariable String idReporte) {
        return service.findById(idReporte);
    }
}