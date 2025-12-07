package cl.salfa.SalfaTaller.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.salfa.SalfaTaller.dto.TallerDTO;
import cl.salfa.SalfaTaller.service.TallerService;

@RestController
@RequestMapping("/api/talleres")
public class TallerController {

    private final TallerService service;

    public TallerController(TallerService service) {
        this.service = service;
    }

    @GetMapping
    public List<TallerDTO> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public TallerDTO getById(@PathVariable Integer id) {
        return service.findById(id);
    }

    @PostMapping
    public TallerDTO create(@RequestBody TallerDTO dto) {
        return service.save(dto);
    }

    @PutMapping("/{id}")
    public TallerDTO update(@PathVariable Integer id, @RequestBody TallerDTO dto) {
        dto.setId(id);
        return service.save(dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }
    
}
