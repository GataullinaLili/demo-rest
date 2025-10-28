package edu.rutmiit.demo.demorest.assemblers;

import edu.rutmiit.demo.demorest.controllers.MedicamentController;
import edu.rutmiit.demo.demorest.model.Medicament;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@Component
public class MedicamentModelAssembler implements RepresentationModelAssembler<Medicament, EntityModel<Medicament>> {

    @Override
    public EntityModel<Medicament> toModel(Medicament medicament) {
        return EntityModel.of(medicament,
                linkTo(methodOn(MedicamentController.class).getMedicamentById(medicament.getId())).withSelfRel(),
                linkTo(methodOn(MedicamentController.class).getAllMedicaments()).withRel("medicaments")
        );
    }
}