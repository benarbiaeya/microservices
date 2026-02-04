package Controller;

import Service.EtudiantService;
import entites.Etudiant;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class EtudiantController {

    private final EtudiantService service;

    @GetMapping
    public List<Etudiant> all() {
        return service.getAll();
    }

    @PostMapping
    public Etudiant save(@RequestBody Etudiant e) {
        return service.save(e);
    }

    @GetMapping("/institut/{id}")
    public List<Etudiant> byInstitut(@PathVariable Long id) {
        return service.getByInstitut(id);
    }
}

