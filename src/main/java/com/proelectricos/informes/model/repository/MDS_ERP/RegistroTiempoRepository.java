package com.proelectricos.informes.model.repository.MDS_ERP;
import com.proelectricos.informes.model.entity.MDS_ERP.RegistroTiempo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.Instant;
import java.util.List;
/**
 * Repositorio Spring Data JPA para la entidad {@link RegistroTiempo}.
 * <p>
 * Extiende {@link JpaRepository} que proporciona operaciones CRUD basicas
 * (findAll, findById, save, delete, existsById, etc.) sin necesidad
 * de escribir SQL manualmente.
 * <p>
 * Los metodos adicionales usan "Query Derivation": Spring genera el SQL
 * automaticamente a partir del nombre del metodo.
 *
 * @see JpaRepository
 */
public interface RegistroTiempoRepository extends JpaRepository<RegistroTiempo, String> {
    /**
     * Busca registros cuyo nombre de centro de trabajo contenga el texto dado
     * (busqueda parcial, ignora mayusculas/minusculas).
     * SQL generado: WHERE LOWER(NOMBRECENTROTRABAJO) LIKE LOWER('%texto%')
     *
     * @param nombrecentrotrabajo texto parcial a buscar
     * @return lista de registros que coinciden
     */
    List<RegistroTiempo> findByNombrecentrotrabajoContainingIgnoreCase(String nombrecentrotrabajo);
    /**
     * Busca registros cuyo tiempofinal este dentro de un rango de fechas.
     * SQL generado: WHERE TIEMPOFINAL BETWEEN :desde AND :hasta
     *
     * @param desde fecha/hora de inicio del rango (inclusive)
     * @param hasta fecha/hora de fin del rango (inclusive)
     * @return lista de registros dentro del rango
     */
    List<RegistroTiempo> findByTiempofinalBetween(Instant desde, Instant hasta);
    /**
     * Combina ambos filtros: nombre de centro de trabajo (parcial) + rango de fechas.
     * SQL generado: WHERE LOWER(NOMBRECENTROTRABAJO) LIKE LOWER('%texto%')
     *               AND TIEMPOFINAL BETWEEN :desde AND :hasta
     *
     * @param nombrecentrotrabajo texto parcial del centro de trabajo
     * @param desde               fecha/hora de inicio (inclusive)
     * @param hasta               fecha/hora de fin (inclusive)
     * @return lista de registros que cumplen ambos criterios
     */
    List<RegistroTiempo> findByNombrecentrotrabajoContainingIgnoreCaseAndTiempofinalBetween(
            String nombrecentrotrabajo, Instant desde, Instant hasta);
}