package Service;



import Repository.EtudiantRepository;

import entites.Etudiant;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EtudiantService {

    private final EtudiantRepository repository;

    public List<Etudiant> getByInstitut(Long institutId) {
        return repository.findAllByInstitutId(institutId);
    }

    public Etudiant save(Etudiant e) {
        return repository.save(e);
    }

    public List<Etudiant> getAll() {
        return repository.findAll();
    }
}

