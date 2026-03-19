package com.proelectricos.informes.model.entity.MDS_ERP;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.time.Instant;
/**
 * Entidad JPA que mapea la tabla {@code RegistroTiempos} en la base de datos
 * SQL Server {@code MDS_ERP}.
 * <p>
 * Cada registro representa un reporte de tiempo de produccion asociado a
 * una orden de produccion (OP), un centro de trabajo y un colaborador.
 * <p>
 * Los backticks en {@code @Table(name)} evitan que la naming strategy de
 * Hibernate convierta el nombre a minusculas/underscores; asi se respeta
 * el nombre exacto de la tabla en SQL Server.
 * <p>
 * Lombok genera automaticamente los getters ({@code @Getter}) y
 * setters ({@code @Setter}) de todos los campos.
 */
@Getter
@Setter
@Entity
@Table(name = "`RegistroTiempos`")
public class RegistroTiempo {
    /** Clave primaria: identificador unico del reporte (max 10 caracteres). */
    @Id
    @Column(name = "IDREPORTE", nullable = false, length = 10)
    private String idreporte;
    /** Marca de tiempo en que se registro el reporte (fecha y hora UTC). */
    @Column(name = "MARCATIEMPO")
    private Instant marcatiempo;
    /** Numero de Orden de Produccion asociada. */
    @Column(name = "OP")
    private Integer op;
    /** Codigo de la referencia/producto (max 20 caracteres). */
    @Column(name = "REFERENCIA", length = 20)
    private String referencia;
    /** Nombre descriptivo de la referencia/producto. */
    @Column(name = "NOMBREREFERENCIA", length = 200)
    private String nombrereferencia;
    /** Codigo del centro de trabajo (max 4 caracteres). */
    @Column(name = "CENTROTRABAJO", length = 4)
    private String centrotrabajo;
    /** Nombre legible del centro de trabajo. */
    @Column(name = "NOMBRECENTROTRABAJO", length = 200)
    private String nombrecentrotrabajo;
    /** Estacion de trabajo dentro del centro de trabajo. */
    @Column(name = "ESTACIONTRABAJO", length = 200)
    private String estaciontrabajo;
    /** Cedula (documento de identidad) del colaborador. */
    @Column(name = "CEDULA")
    private Integer cedula;
    /** Nombre completo del colaborador. */
    @Column(name = "COLABORADOR", length = 200)
    private String colaborador;
    /** Tiempo estandar asignado a la operacion (en minutos, 14 digitos, 4 decimales). */
    @Column(name = "TIEMPOESTANDAR", precision = 14, scale = 4)
    private BigDecimal tiempoestandar;
    /** Tipo de tiempo registrado (ej: productivo, improductivo). */
    @Column(name = "TIPOTIEMPO", length = 200)
    private String tipotiempo;
    /** Fecha/hora UTC en que finalizo la actividad. */
    @Column(name = "TIEMPOFINAL")
    private Instant tiempofinal;
    /** Tiempo efectivamente reportado por el colaborador (en minutos). */
    @Column(name = "TIEMPOREPORTADO", precision = 14, scale = 4)
    private BigDecimal tiemporeportado;
    /** Cantidad de unidades de flujo procesadas. */
    @Column(name = "CANTUNDFLUJO")
    private Integer cantundflujo;
    /** Descripcion detallada de la actividad (texto largo, @Lob). */
    @Lob
    @Column(name = "ACTIVIDAD")
    private String actividad;
    /** Observaciones adicionales del reporte. */
    @Column(name = "OBSERVACIONES", length = 200)
    private String observaciones;
    /** Estado actual del reporte (ej: Abierto, Cerrado). */
    @Column(name = "ESTADO", length = 100)
    private String estado;
    /** ID del siguiente registro en la cadena (para trazabilidad). */
    @Column(name = "NEXTID", length = 200)
    private String nextid;
    /** Limite minimo (en minutos). */
    @Column(name = "LMIN")
    private Integer lmin;
    /** Descripcion corta del tipo de reporte. */
    @Column(name = "DESCRIP", length = 200)
    private String descrip;
}