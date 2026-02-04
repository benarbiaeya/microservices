package controller ;
import Entity.Institut;
import Service.InstitutService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/institutes")
@RequiredArgsConstructor
public class InstitutController {

    private final InstitutService service;

    @GetMapping
    public List<Institut> all() {
        return service.getAll();
    }

    @PostMapping
    public Institut save(@RequestBody Institut institut) {
        return service.save(institut);
    }

    @GetMapping("/{id}")
    public Map<String, Object> details(@PathVariable Long id) {
        return service.getDetails(id);
    }
}
