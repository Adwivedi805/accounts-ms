package com.ad.accounts_ms;

import com.ad.accounts_ms.dto.AccountsContactInfoDto;
import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableFeignClients
/*@ComponentScans({ @ComponentScan("com.mwzera.accounts.controller") })
@EnableJpaRepositories("com.mwzera.accounts.repository")
@EntityScan("com.mwzera.accounts.model")*/
@EnableJpaAuditing(auditorAwareRef = "auditAwareImpl")
@EnableConfigurationProperties(value = {AccountsContactInfoDto.class})
@OpenAPIDefinition(
        info = @Info(
                title = "Accounts microservice REST API Documentation",
                description = "MS-Bank Accounts microservice REST API Documentation",
                version = "v1",
                contact = @Contact(
                        name = "Madan Reddy",
                        email = "tutor@mwzera.com",
                        url = "https://www.mwzera.com"
                ),
                license = @License(
                        name = "Apache 2.0",
                        url = "https://www.mwzera.com"
                )
        ),
        externalDocs = @ExternalDocumentation(
                description =  "MS-Bank Accounts microservice REST API Documentation",
                url = "https://www.mwzera.com/swagger-ui.html"
        )
)
public class AccountsMsApplication {

	public static void main(String[] args) {
		SpringApplication.run(AccountsMsApplication.class, args);
	}

}
