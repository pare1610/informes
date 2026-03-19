package com.proelectricos.informes.service.MDS_ERP;
import com.proelectricos.informes.model.dto.MDS_ERP.RTCentroCostoDto;
import java.time.Instant;
import java.util.List;
/**
 * Contrato de servicio de solo lectura para consultas de centro de costo.
 * <p>
 * A diferencia de {@link RegistroTiempoService} (CRUD completo), este
 * servicio expone unicamente operaciones de consulta porque
 * {@link RTCentroCostoDto} es inmutable (solo lectura).
 * <p>
 * La implementacion concreta es {@link RTCentroCostoServiceImpl}.
 */
public interface RTCentroCostoService {
    /** Obtiene todos los registros proyectados como centro de costo. */
    List<RTCentroCostoDto> findAll();
    /**
     * Filtra registros por centro de trabajo y/o rango de fechas.
     * Todos los parametros son opcionales (pueden ser null).
     *
     * @param centroCosto texto parcial del nombre del centro de trabajo
     * @param desde       fecha/hora inicio del rango (inclusive)
     * @param hasta       fecha/hora fin del rango (inclusive)
     * @return lista filtrada de DTOs
     */
    List<RTCentroCostoDto> findByFilters(String centroCosto, Instant desde, Instant hasta);
    /** Obtiene un registro por su ID de reporte. */
    RTCentroCostoDto findById(String idReporte);
}