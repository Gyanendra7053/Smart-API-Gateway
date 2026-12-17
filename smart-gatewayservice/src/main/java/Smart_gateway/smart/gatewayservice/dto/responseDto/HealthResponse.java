package Smart_gateway.smart.gatewayservice.dto.responseDto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class HealthResponse {

    private String serviceName;
    private String serviceDescription;
    private String appStatus;

}
