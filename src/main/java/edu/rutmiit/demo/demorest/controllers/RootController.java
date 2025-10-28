package edu.rutmiit.demo.demorest.controllers;

import org.springframework.hateoas.RepresentationModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
public class RootController {

    @GetMapping
    public RepresentationModel root() {
        RepresentationModel rootModel = new RepresentationModel();
        rootModel.add(linkTo(methodOn(MedicamentController.class).getAllMedicaments()).withRel("medicaments"));
        rootModel.add(linkTo(methodOn(ManufacturerController.class).getAllManufacturers()).withRel("manufacturers"));
        return rootModel;
    }
}