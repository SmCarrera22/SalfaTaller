package cl.salfa.SalfaTaller.mapper;

import cl.salfa.SalfaTaller.dto.TallerDTO;
import cl.salfa.SalfaTaller.entity.TallerEntity;

public class TallerMapper {

    public static TallerDTO toDto(TallerEntity e) {
        TallerDTO dto = new TallerDTO();
        dto.setId(e.getId());
        dto.setNombre(e.getNombre());
        dto.setRut(e.getRut());
        dto.setCodigoVerificador(e.getCodigoVerificador());
        dto.setTipo(e.getTipo());
        dto.setDireccion(e.getDireccion());
        dto.setEncargado(e.getEncargado());
        return dto;
    }

    public static TallerEntity toEntity(TallerDTO dto) {
        TallerEntity e = new TallerEntity();
        e.setId(dto.getId());
        e.setNombre(dto.getNombre());
        e.setRut(dto.getRut());
        e.setCodigoVerificador(dto.getCodigoVerificador());
        e.setTipo(dto.getTipo());
        e.setDireccion(dto.getDireccion());
        e.setEncargado(dto.getEncargado());
        return e;
    }
}
