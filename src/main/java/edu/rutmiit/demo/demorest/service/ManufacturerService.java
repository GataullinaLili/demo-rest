package edu.rutmiit.demo.demorest.service;

import edu.rutmiit.demo.demorest.model.Manufacturer;
import edu.rutmiit.demo.demorest.storage.InMemoryStorage;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ManufacturerService {

    public List<Manufacturer> getAllManufacturers() {
        return InMemoryStorage.getAllManufacturers();
    }

    public Manufacturer getManufacturerById(Long id) {
        return InMemoryStorage.getManufacturerById(id);
    }

    public Manufacturer createManufacturer(Manufacturer manufacturer) {
        return InMemoryStorage.saveManufacturer(manufacturer);
    }

    public Manufacturer updateManufacturer(Long id, Manufacturer manufacturer) {
        manufacturer.setId(id);
        return InMemoryStorage.saveManufacturer(manufacturer);
    }

    public void deleteManufacturer(Long id) {
        InMemoryStorage.deleteManufacturer(id);
    }
}