package cl.salfa.SalfaTaller.service;

import java.util.List;

import org.springframework.stereotype.Service;

import cl.salfa.SalfaTaller.dto.TallerDTO;
import cl.salfa.SalfaTaller.entity.TallerEntity;
import cl.salfa.SalfaTaller.mapper.TallerMapper;
import cl.salfa.SalfaTaller.repository.TallerRepository;

@Service
public class TallerService {

    private final TallerRepository repository;

    public TallerService(TallerRepository repository) {
        this.repository = repository;
    }

    public List<TallerDTO> findAll() {
        return repository.findAll()
                .stream()
                .map(TallerMapper::toDto)
                .toList();
    }

    public TallerDTO findById(Integer id) {
        return repository.findById(id)
                .map(TallerMapper::toDto)
                .orElse(null);
    }

    public TallerDTO save(TallerDTO dto) {
        TallerEntity entity = TallerMapper.toEntity(dto);
        return TallerMapper.toDto(repository.save(entity));
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }
    
}
