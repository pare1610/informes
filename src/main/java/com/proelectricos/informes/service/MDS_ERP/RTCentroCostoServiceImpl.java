package com.proelectricos.informes.service.MDS_ERP;
import com.proelectricos.informes.model.dto.MDS_ERP.RTCentroCostoDto;
import com.proelectricos.informes.model.entity.MDS_ERP.RegistroTiempo;
import com.proelectricos.informes.model.repository.MDS_ERP.RegistroTiempoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.time.Instant;
import java.util.List;
/**
 * Implementacion del servicio de consulta para centro de costo.
 * <p>
 * Reutiliza {@link RegistroTiempoRepository} (no necesita un repositorio
 * propio) y proyecta la entidad completa a {@link RTCentroCostoDto}
 * con solo 4 campos relevantes.
 * <p>
 * El metodo {@code findByFilters} decide que query del repositorio invocar
 * segun los parametros que lleguen con valor (no null).
 */
@Service
public class RTCentroCostoServiceImpl implements RTCentroCostoService {
    private final RegistroTiempoRepository repository;
    public RTCentroCostoServiceImpl(RegistroTiempoRepository repository) {
        this.repository = repository;
    }
    /** Trae todos los registros y los proyecta a DTO resumido. */
    @Override
    public List<RTCentroCostoDto> findAll() {
        return repository.findAll().stream().map(this::toDto).toList();
    }
    /**
     * Aplica filtros opcionales combinados.
     * <ul>
     *   <li>centroCosto + fechas -> query combinada</li>
     *   <li>solo centroCosto     -> query por nombre (LIKE)</li>
     *   <li>solo fechas          -> query por rango (BETWEEN)</li>
     *   <li>ninguno              -> findAll</li>
     * </ul>
     */
    @Override
    public List<RTCentroCostoDto> findByFilters(String centroCosto, Instant desde, Instant hasta) {
        boolean hasCentro = centroCosto != null && !centroCosto.isBlank();
        boolean hasFechas = desde != null && hasta != null;
        List<RegistroTiempo> resultados;
        if (hasCentro && hasFechas) {
            // Filtro combinado: nombre parcial + rango de fechas
            resultados = repository.findByNombrecentrotrabajoContainingIgnoreCaseAndTiempofinalBetween(
                    centroCosto, desde, hasta);
        } else if (hasCentro) {
            // Solo filtro por nombre de centro de trabajo
            resultados = repository.findByNombrecentrotrabajoContainingIgnoreCase(centroCosto);
        } else if (hasFechas) {
            // Solo filtro por rango de fechas
            resultados = repository.findByTiempofinalBetween(desde, hasta);
        } else {
            // Sin filtros: trae todo
            resultados = repository.findAll();
        }
        return resultados.stream().map(this::toDto).toList();
    }
    /** Busca un registro por ID; lanza 404 si no existe. */
    @Override
    public RTCentroCostoDto findById(String idReporte) {
        RegistroTiempo entity = repository.findById(idReporte)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "No se encontro el registro con idreporte: " + idReporte));
        return toDto(entity);
    }
    /**
     * Convierte la entidad completa a un DTO resumido con solo
     * los 4 campos relevantes para reportes de centro de costo.
     */
    private RTCentroCostoDto toDto(RegistroTiempo entity) {
        return new RTCentroCostoDto(
                entity.getIdreporte(),
                entity.getNombrecentrotrabajo(),
                entity.getTiempofinal(),
                entity.getTiemporeportado()
        );
    }
}