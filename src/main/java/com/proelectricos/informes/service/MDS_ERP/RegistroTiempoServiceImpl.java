package com.proelectricos.informes.service.MDS_ERP;
import com.proelectricos.informes.model.dto.MDS_ERP.RegistroTiempoDto;
import com.proelectricos.informes.model.entity.MDS_ERP.RegistroTiempo;
import com.proelectricos.informes.model.repository.MDS_ERP.RegistroTiempoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
/**
 * Implementacion del servicio CRUD para {@link RegistroTiempo}.
 * <p>
 * {@code @Service} registra esta clase como bean de Spring; al existir
 * una sola implementacion de {@link RegistroTiempoService}, Spring la
 * inyecta automaticamente donde se necesite.
 * <p>
 * Responsabilidades:
 * <ul>
 *   <li>Validar reglas de negocio (ej: ID obligatorio, no duplicar).</li>
 *   <li>Convertir entre Entity y DTO (metodos toDto / toEntity / applyDto).</li>
 *   <li>Delegar la persistencia al {@link RegistroTiempoRepository}.</li>
 *   <li>Lanzar excepciones HTTP adecuadas (404, 400, 409).</li>
 * </ul>
 */
@Service
public class RegistroTiempoServiceImpl implements RegistroTiempoService {
    private final RegistroTiempoRepository repository;
    /** Inyeccion de dependencias por constructor (recomendada sobre @Autowired). */
    public RegistroTiempoServiceImpl(RegistroTiempoRepository repository) {
        this.repository = repository;
    }
    /** Obtiene todos los registros y los convierte a DTO. */
    @Override
    public List<RegistroTiempoDto> findAll() {
        return repository.findAll().stream().map(this::toDto).toList();
    }
    /** Busca un registro por ID; lanza 404 si no existe. */
    @Override
    public RegistroTiempoDto findById(String idReporte) {
        RegistroTiempo entity = findEntityById(idReporte);
        return toDto(entity);
    }
    /**
     * Crea un nuevo registro.
     * Valida que el ID no sea nulo/vacio (400) y que no exista ya (409).
     */
    @Override
    public RegistroTiempoDto create(RegistroTiempoDto dto) {
        if (dto.getIdreporte() == null || dto.getIdreporte().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El idreporte es obligatorio");
        }
        if (repository.existsById(dto.getIdreporte())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ya existe un registro con ese idreporte");
        }
        RegistroTiempo saved = repository.save(toEntity(dto));
        return toDto(saved);
    }
    /**
     * Actualiza un registro existente.
     * Busca la entidad, le aplica los nuevos valores del DTO y guarda.
     */
    @Override
    public RegistroTiempoDto update(String idReporte, RegistroTiempoDto dto) {
        RegistroTiempo existing = findEntityById(idReporte);
        applyDto(existing, dto);
        existing.setIdreporte(idReporte); // preserva el ID original de la URL
        RegistroTiempo updated = repository.save(existing);
        return toDto(updated);
    }
    /** Elimina un registro; lanza 404 si no existe. */
    @Override
    public void delete(String idReporte) {
        RegistroTiempo existing = findEntityById(idReporte);
        repository.delete(existing);
    }
    // ======================== Metodos auxiliares privados ========================
    /** Busca la entidad por ID o lanza 404 NOT_FOUND. */
    private RegistroTiempo findEntityById(String idReporte) {
        return repository.findById(idReporte)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "No se encontro el registro con idreporte: " + idReporte));
    }
    /** Convierte una entidad JPA a DTO para enviar al frontend. */
    private RegistroTiempoDto toDto(RegistroTiempo entity) {
        return new RegistroTiempoDto(
                entity.getIdreporte(),
                entity.getMarcatiempo(),
                entity.getOp(),
                entity.getReferencia(),
                entity.getNombrereferencia(),
                entity.getCentrotrabajo(),
                entity.getNombrecentrotrabajo(),
                entity.getEstaciontrabajo(),
                entity.getCedula(),
                entity.getColaborador(),
                entity.getTiempoestandar(),
                entity.getTipotiempo(),
                entity.getTiempofinal(),
                entity.getTiemporeportado(),
                entity.getCantundflujo(),
                entity.getActividad(),
                entity.getObservaciones(),
                entity.getEstado(),
                entity.getNextid(),
                entity.getLmin(),
                entity.getDescrip()
        );
    }
    /** Convierte un DTO a una nueva entidad JPA (para crear). */
    private RegistroTiempo toEntity(RegistroTiempoDto dto) {
        RegistroTiempo entity = new RegistroTiempo();
        applyDto(entity, dto);
        return entity;
    }
    /** Copia los valores del DTO a una entidad existente (para actualizar). */
    private void applyDto(RegistroTiempo entity, RegistroTiempoDto dto) {
        entity.setIdreporte(dto.getIdreporte());
        entity.setMarcatiempo(dto.getMarcatiempo());
        entity.setOp(dto.getOp());
        entity.setReferencia(dto.getReferencia());
        entity.setNombrereferencia(dto.getNombrereferencia());
        entity.setCentrotrabajo(dto.getCentrotrabajo());
        entity.setNombrecentrotrabajo(dto.getNombrecentrotrabajo());
        entity.setEstaciontrabajo(dto.getEstaciontrabajo());
        entity.setCedula(dto.getCedula());
        entity.setColaborador(dto.getColaborador());
        entity.setTiempoestandar(dto.getTiempoestandar());
        entity.setTipotiempo(dto.getTipotiempo());
        entity.setTiempofinal(dto.getTiempofinal());
        entity.setTiemporeportado(dto.getTiemporeportado());
        entity.setCantundflujo(dto.getCantundflujo());
        entity.setActividad(dto.getActividad());
        entity.setObservaciones(dto.getObservaciones());
        entity.setEstado(dto.getEstado());
        entity.setNextid(dto.getNextid());
        entity.setLmin(dto.getLmin());
        entity.setDescrip(dto.getDescrip());
    }
}