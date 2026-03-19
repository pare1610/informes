package com.proelectricos.informes.model.dto.MDS_ERP;
import com.proelectricos.informes.model.entity.MDS_ERP.RegistroTiempo;
import lombok.Value;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
/**
 * DTO de proyeccion/resumen para {@link RegistroTiempo}, enfocado en
 * informacion de centro de costo.
 * <p>
 * Solo expone 4 campos relevantes para reportes de centro de costo,
 * a diferencia de {@link RegistroTiempoDto} que expone todos los campos.
 * <p>
 * {@code @Value} de Lombok lo convierte en una clase inmutable:
 * <ul>
 *   <li>Todos los campos son {@code private final}.</li>
 *   <li>Solo genera getters (NO setters).</li>
 *   <li>Genera constructor con todos los parametros, toString, equals y hashCode.</li>
 * </ul>
 * Al ser inmutable, es ideal para consultas de solo lectura.
 */
@Value
public class RTCentroCostoDto implements Serializable {
    String idreporte;           // ID unico del reporte
    String nombrecentrotrabajo; // Nombre del centro de trabajo (centro de costo)
    Instant tiempofinal;        // Fecha/hora de finalizacion de la actividad
    BigDecimal tiemporeportado; // Tiempo reportado por el colaborador (minutos)
}