package edu.rutmiit.demo.demorest.graphql;

import edu.rutmiit.demo.demorest.model.Medicament;
import edu.rutmiit.demo.demorest.service.MedicamentService;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class MedicamentDataFetcher {

    @Autowired
    private MedicamentService medicamentService;

    public DataFetcher<List<Medicament>> getAllMedicaments() {
        return environment -> medicamentService.getAllMedicaments();
    }

    public DataFetcher<Medicament> getMedicamentById() {
        return environment -> {
            Long id = Long.parseLong(environment.getArgument("id"));
            return medicamentService.getMedicamentById(id);
        };
    }
}