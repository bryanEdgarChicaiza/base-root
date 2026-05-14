package com.ec.be.tool.base;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Import;
import com.ec.be.tool.base.config.BaseConfiguration;

@SpringBootApplication(scanBasePackages = "com.ec.be.tool.base")
@Import(BaseConfiguration.class)
public class BaseApplication {

	public static void main(String[] args) {
		SpringApplication.run(BaseApplication.class, args);
	}

}
