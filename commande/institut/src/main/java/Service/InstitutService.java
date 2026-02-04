package Service ;

import Client.EtudiantClient;
import Entity.Institut;
import Repository.InstitutRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class InstitutService {

    private final InstitutRepository repository;
    private final EtudiantClient etudiantClient;

    public List<Institut> getAll() {
        return repository.findAll();
    }

    public Institut save(Institut institut) {
        return repository.save(institut);
    }

    public Map<String, Object> getDetails(Long id) {
        Institut institut = repository.findById(id).orElseThrow();
        List<Map<String, Object>> etudiants = etudiantClient.getEtudiants(id);

        Map<String, Object> response = new HashMap<>();
        response.put("institut", institut);
        response.put("etudiants", etudiants);

        return response;
    }
}
