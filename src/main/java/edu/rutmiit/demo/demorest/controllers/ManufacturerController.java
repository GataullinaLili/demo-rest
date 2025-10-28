package edu.rutmiit.demo.demorest.controllers;

import edu.rutmiit.demo.demorest.assemblers.ManufacturerModelAssembler;
import edu.rutmiit.demo.demorest.model.Manufacturer;
import edu.rutmiit.demo.demorest.service.ManufacturerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/api/manufacturers")
public class ManufacturerController {

    @Autowired
    private ManufacturerService manufacturerService;

    @Autowired
    private ManufacturerModelAssembler assembler;

    @GetMapping
    public CollectionModel<EntityModel<Manufacturer>> getAllManufacturers() {
        List<EntityModel<Manufacturer>> manufacturers = manufacturerService.getAllManufacturers().stream()
                .map(assembler::toModel)
                .collect(Collectors.toList());

        return CollectionModel.of(manufacturers,
                linkTo(methodOn(ManufacturerController.class).getAllManufacturers()).withSelfRel());
    }

    @GetMapping("/{id}")
    public EntityModel<Manufacturer> getManufacturerById(@PathVariable Long id) {
        Manufacturer manufacturer = manufacturerService.getManufacturerById(id);
        return assembler.toModel(manufacturer);
    }

    @PostMapping
    public ResponseEntity<EntityModel<Manufacturer>> createManufacturer(@RequestBody Manufacturer manufacturer) {
        Manufacturer newManufacturer = manufacturerService.createManufacturer(manufacturer);
        return ResponseEntity
                .created(linkTo(methodOn(ManufacturerController.class).getManufacturerById(newManufacturer.getId())).toUri())
                .body(assembler.toModel(newManufacturer));
    }

    @PutMapping("/{id}")
    public EntityModel<Manufacturer> updateManufacturer(@PathVariable Long id, @RequestBody Manufacturer manufacturer) {
        Manufacturer updatedManufacturer = manufacturerService.updateManufacturer(id, manufacturer);
        return assembler.toModel(updatedManufacturer);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteManufacturer(@PathVariable Long id) {
        manufacturerService.deleteManufacturer(id);
        return ResponseEntity.noContent().build();
    }
}