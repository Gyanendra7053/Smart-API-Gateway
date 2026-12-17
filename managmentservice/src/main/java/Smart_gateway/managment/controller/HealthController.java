package Smart_gateway.managment.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import Smart_gateway.managment.dto.responseDto.HealthResponse;

@Controller
@RequestMapping("/health")
public class HealthController {

    private String serviceName;
    private String serviceDescription;

    public HealthController(@Value("${info.app.name}") String serviceName,
            @Value("${info.app.description}") String serviceDescription) {

        this.serviceName = serviceName;
        this.serviceDescription = serviceDescription;
    }

    @GetMapping
    public ResponseEntity<HealthResponse> health() {
        return ResponseEntity.ok(new HealthResponse(serviceName, serviceDescription, "up"));
    }

}
