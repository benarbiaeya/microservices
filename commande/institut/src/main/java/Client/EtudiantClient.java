package Client;





import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

public interface EtudiantClient {

    @GetMapping("/api/students/institut/{id}")
    List<Map<String, Object>> getEtudiants(@PathVariable("id") Long institutId);
}
