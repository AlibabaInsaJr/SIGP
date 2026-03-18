package mz.gov.incm.SIGP.core.controller;

import mz.gov.incm.SIGP.core.dto.LocationDTO;
import mz.gov.incm.SIGP.core.services.LocationService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/locations")
public class LocationController {

    private final LocationService service;

    public LocationController(LocationService service) {
        this.service = service;
    }

    @PostMapping
    public LocationDTO create(@Valid @RequestBody LocationDTO dto) {
        return service.create(dto);
    }

    @GetMapping
    public List<LocationDTO> list() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public LocationDTO findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PutMapping("/{id}")
    public LocationDTO update(@PathVariable Long id,
                              @Valid @RequestBody LocationDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}