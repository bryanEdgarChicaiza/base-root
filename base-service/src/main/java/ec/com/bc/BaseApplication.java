package ec.com.bc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Import;
import ec.com.bc.config.BaseConfiguration;

@SpringBootApplication(scanBasePackages = "ec.com.bc")
@Import(BaseConfiguration.class)
public class BaseApplication {

	public static void main(String[] args) {
		SpringApplication.run(BaseApplication.class, args);
	}

}
