package com.proelectricos.informes.service.MDS_ERP;
import com.proelectricos.informes.model.dto.MDS_ERP.RegistroTiempoDto;
import java.util.List;
/**
 * Contrato de servicio para operaciones CRUD sobre RegistroTiempo.
 * <p>
 * Define los metodos de negocio que el controller puede invocar.
 * La implementacion concreta es {@link RegistroTiempoServiceImpl}.
 * <p>
 * Usar una interfaz permite:
 * <ul>
 *   <li>Desacoplar el controller de la implementacion concreta.</li>
 *   <li>Facilitar pruebas unitarias con mocks.</li>
 *   <li>Cambiar la implementacion sin afectar al controller.</li>
 * </ul>
 */
public interface RegistroTiempoService {
    /** Obtiene todos los registros de tiempo. */
    List<RegistroTiempoDto> findAll();
    /** Obtiene un registro por su ID de reporte. */
    RegistroTiempoDto findById(String idReporte);
    /** Crea un nuevo registro de tiempo. */
    RegistroTiempoDto create(RegistroTiempoDto dto);
    /** Actualiza un registro existente identificado por su ID. */
    RegistroTiempoDto update(String idReporte, RegistroTiempoDto dto);
    /** Elimina un registro por su ID. */
    void delete(String idReporte);
}