package com.wms.user;

import com.wms.commons.config.FileStorageConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Import;

@SpringBootApplication
//@SpringBootApplication(scanBasePackages = {"com.wms.user", "com.wms.commons"})
@Import(FileStorageConfig.class)
public class UserWsApplication {

	public static void main(String[] args) {
		SpringApplication.run(UserWsApplication.class, args);
	}

}
