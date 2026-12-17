package Smart_gateway.managment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

@SpringBootApplication(exclude=DataSourceAutoConfiguration.class)
public class ManagmentserviceApplication {

	public static void main(String[] args) {
		SpringApplication.run(ManagmentserviceApplication.class, args);
	}

}
