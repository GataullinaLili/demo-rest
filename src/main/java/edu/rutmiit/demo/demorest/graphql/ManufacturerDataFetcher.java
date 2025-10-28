package edu.rutmiit.demo.demorest.graphql;

import edu.rutmiit.demo.demorest.model.Manufacturer;
import edu.rutmiit.demo.demorest.service.ManufacturerService;
import graphql.schema.DataFetcher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ManufacturerDataFetcher {

    @Autowired
    private ManufacturerService manufacturerService;

    public DataFetcher<List<Manufacturer>> getAllManufacturers() {
        return environment -> manufacturerService.getAllManufacturers();
    }

    public DataFetcher<Manufacturer> getManufacturerById() {
        return environment -> {
            Long id = Long.parseLong(environment.getArgument("id"));
            return manufacturerService.getManufacturerById(id);
        };
    }
}