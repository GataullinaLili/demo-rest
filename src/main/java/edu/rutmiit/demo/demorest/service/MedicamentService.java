package edu.rutmiit.demo.demorest.service;

import edu.rutmiit.demo.demorest.model.Medicament;
import edu.rutmiit.demo.demorest.storage.InMemoryStorage;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedicamentService {

    public List<Medicament> getAllMedicaments() {
        return InMemoryStorage.getAllMedicaments();
    }

    public Medicament getMedicamentById(Long id) {
        return InMemoryStorage.getMedicamentById(id);
    }

    public Medicament createMedicament(Medicament medicament) {
        return InMemoryStorage.saveMedicament(medicament);
    }

    public Medicament updateMedicament(Long id, Medicament medicament) {
        medicament.setId(id);
        return InMemoryStorage.saveMedicament(medicament);
    }

    public void deleteMedicament(Long id) {
        InMemoryStorage.deleteMedicament(id);
    }

    public List<Medicament> searchMedicaments(String query) {
        return InMemoryStorage.searchMedicaments(query);
    }
}