package edu.rutmiit.demo.demorest.controllers;

import edu.rutmiit.demo.demorest.assemblers.MedicamentModelAssembler;
import edu.rutmiit.demo.demorest.model.Medicament;
import edu.rutmiit.demo.demorest.service.MedicamentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/api/medicaments")
public class MedicamentController {

    @Autowired
    private MedicamentService medicamentService;

    @Autowired
    private MedicamentModelAssembler assembler;

    @GetMapping
    public CollectionModel<EntityModel<Medicament>> getAllMedicaments() {
        List<EntityModel<Medicament>> medicaments = medicamentService.getAllMedicaments().stream()
                .map(assembler::toModel)
                .collect(Collectors.toList());

        return CollectionModel.of(medicaments,
                linkTo(methodOn(MedicamentController.class).getAllMedicaments()).withSelfRel());
    }

    @GetMapping("/{id}")
    public EntityModel<Medicament> getMedicamentById(@PathVariable Long id) {
        Medicament medicament = medicamentService.getMedicamentById(id);
        return assembler.toModel(medicament);
    }

    @PostMapping
    public ResponseEntity<EntityModel<Medicament>> createMedicament(@RequestBody Medicament medicament) {
        Medicament newMedicament = medicamentService.createMedicament(medicament);
        return ResponseEntity
                .created(linkTo(methodOn(MedicamentController.class).getMedicamentById(newMedicament.getId())).toUri())
                .body(assembler.toModel(newMedicament));
    }

    @PutMapping("/{id}")
    public EntityModel<Medicament> updateMedicament(@PathVariable Long id, @RequestBody Medicament medicament) {
        Medicament updatedMedicament = medicamentService.updateMedicament(id, medicament);
        return assembler.toModel(updatedMedicament);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteMedicament(@PathVariable Long id) {
        medicamentService.deleteMedicament(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public CollectionModel<EntityModel<Medicament>> searchMedicaments(@RequestParam String query) {
        List<EntityModel<Medicament>> medicaments = medicamentService.searchMedicaments(query).stream()
                .map(assembler::toModel)
                .collect(Collectors.toList());

        return CollectionModel.of(medicaments,
                linkTo(methodOn(MedicamentController.class).searchMedicaments(query)).withSelfRel());
    }
}