package com.proelectricos.informes.model.dto.MDS_ERP;
import com.proelectricos.informes.model.entity.MDS_ERP.RegistroTiempo;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
/**
 * DTO (Data Transfer Object) completo para {@link RegistroTiempo}.
 * <p>
 * Contiene TODOS los campos de la entidad. Se usa para las operaciones
 * CRUD completas (crear, leer, actualizar) a traves de la API REST.
 * <p>
 * Anotaciones Lombok:
 * <ul>
 *   <li>{@code @Data} - genera getters, setters, toString, equals y hashCode.</li>
 *   <li>{@code @NoArgsConstructor} - constructor sin parametros (requerido por Jackson para deserializar JSON).</li>
 *   <li>{@code @AllArgsConstructor} - constructor con todos los campos (usado en el mapeo entity -> DTO).</li>
 * </ul>
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegistroTiempoDto implements Serializable {
    String idreporte;           // ID unico del reporte
    Instant marcatiempo;        // Fecha/hora del registro
    Integer op;                 // Orden de produccion
    String referencia;          // Codigo de referencia
    String nombrereferencia;    // Nombre de la referencia
    String centrotrabajo;       // Codigo del centro de trabajo
    String nombrecentrotrabajo; // Nombre del centro de trabajo
    String estaciontrabajo;     // Estacion de trabajo
    Integer cedula;             // Cedula del colaborador
    String colaborador;         // Nombre del colaborador
    BigDecimal tiempoestandar;  // Tiempo estandar (minutos)
    String tipotiempo;          // Tipo de tiempo
    Instant tiempofinal;        // Fecha/hora de finalizacion
    BigDecimal tiemporeportado; // Tiempo reportado (minutos)
    Integer cantundflujo;       // Unidades de flujo
    String actividad;           // Descripcion de la actividad
    String observaciones;       // Observaciones
    String estado;              // Estado del reporte
    String nextid;              // ID siguiente registro
    Integer lmin;               // Limite minimo
    String descrip;             // Descripcion corta
}