package de.tollcollect.pactproducerspringboot.web;

import de.tollcollect.pactproducerspringboot.service.StateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HalloController {

    @Autowired(required = false)
    private StateService stateService;

    @GetMapping("/hallo")
    public HalloResponse hallo() {
        return new HalloResponse("OK", "Hallo");
    }

    @GetMapping("/hello")
    public ResponseEntity<HalloResponse> hello(@RequestParam(required = false) String notFound) {
        if ("true".equals(notFound) || (stateService != null && stateService.isNotFoundState())) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(new HalloResponse("OK", "Hallo", null, "Quarkus"));
    }
}
