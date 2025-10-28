package edu.rutmiit.demo.demorest.storage;

import edu.rutmiit.demo.demorest.exception.ResourceNotFoundException;
import edu.rutmiit.demo.demorest.model.Medicament;
import edu.rutmiit.demo.demorest.model.Manufacturer;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Component
public class InMemoryStorage {

    private static final Map<Long, Medicament> medicaments = new HashMap<>();
    private static final Map<Long, Manufacturer> manufacturers = new HashMap<>();
    private static final AtomicLong medicamentIdCounter = new AtomicLong(1);
    private static final AtomicLong manufacturerIdCounter = new AtomicLong(1);

    static {
        // Initialize with sample data
        Manufacturer pfizer = new Manufacturer(manufacturerIdCounter.getAndIncrement(),
                "Pfizer", "USA", new BigDecimal("25.50"));
        Manufacturer novartis = new Manufacturer(manufacturerIdCounter.getAndIncrement(),
                "Novartis", "Switzerland", new BigDecimal("18.75"));

        manufacturers.put(pfizer.getId(), pfizer);
        manufacturers.put(novartis.getId(), novartis);

        medicaments.put(medicamentIdCounter.getAndIncrement(),
                new Medicament(medicamentIdCounter.get(), "Aspirin", "Acetylsalicylic acid",
                        "PTN001", "BATCH-A-001", LocalDate.of(2025, 12, 31), pfizer.getId()));
        medicaments.put(medicamentIdCounter.getAndIncrement(),
                new Medicament(medicamentIdCounter.get(), "Ibuprofen", "Ibuprofen",
                        "PTN002", "BATCH-B-001", LocalDate.of(2024, 6, 30), novartis.getId()));
    }

    public static List<Medicament> getAllMedicaments() {
        return new ArrayList<>(medicaments.values());
    }

    public static Medicament getMedicamentById(Long id) {
        Medicament medicament = medicaments.get(id);
        if (medicament == null) {
            throw new ResourceNotFoundException("Medicament not found with id: " + id);
        }
        return medicament;
    }

    public static Medicament saveMedicament(Medicament medicament) {
        if (medicament.getId() == null) {
            medicament.setId(medicamentIdCounter.getAndIncrement());
        }
        medicaments.put(medicament.getId(), medicament);
        return medicament;
    }

    public static void deleteMedicament(Long id) {
        if (!medicaments.containsKey(id)) {
            throw new ResourceNotFoundException("Medicament not found with id: " + id);
        }
        medicaments.remove(id);
    }

    public static List<Medicament> searchMedicaments(String query) {
        String lowerQuery = query.toLowerCase();
        return medicaments.values().stream()
                .filter(m -> m.getName().toLowerCase().contains(lowerQuery) ||
                        m.getMnn().toLowerCase().contains(lowerQuery) ||
                        m.getPtn().toLowerCase().contains(lowerQuery))
                .collect(Collectors.toList());
    }

    public static List<Manufacturer> getAllManufacturers() {
        return new ArrayList<>(manufacturers.values());
    }

    public static Manufacturer getManufacturerById(Long id) {
        Manufacturer manufacturer = manufacturers.get(id);
        if (manufacturer == null) {
            throw new ResourceNotFoundException("Manufacturer not found with id: " + id);
        }
        return manufacturer;
    }

    public static Manufacturer saveManufacturer(Manufacturer manufacturer) {
        if (manufacturer.getId() == null) {
            manufacturer.setId(manufacturerIdCounter.getAndIncrement());
        }
        manufacturers.put(manufacturer.getId(), manufacturer);
        return manufacturer;
    }

    public static void deleteManufacturer(Long id) {
        if (!manufacturers.containsKey(id)) {
            throw new ResourceNotFoundException("Manufacturer not found with id: " + id);
        }
        manufacturers.remove(id);
    }
}