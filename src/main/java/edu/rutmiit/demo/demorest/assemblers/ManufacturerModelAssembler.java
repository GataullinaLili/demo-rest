package edu.rutmiit.demo.demorest.assemblers;

import edu.rutmiit.demo.demorest.controllers.ManufacturerController;
import edu.rutmiit.demo.demorest.model.Manufacturer;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@Component
public class ManufacturerModelAssembler implements RepresentationModelAssembler<Manufacturer, EntityModel<Manufacturer>> {

    @Override
    public EntityModel<Manufacturer> toModel(Manufacturer manufacturer) {
        return EntityModel.of(manufacturer,
                linkTo(methodOn(ManufacturerController.class).getManufacturerById(manufacturer.getId())).withSelfRel(),
                linkTo(methodOn(ManufacturerController.class).getAllManufacturers()).withRel("manufacturers")
        );
    }
}