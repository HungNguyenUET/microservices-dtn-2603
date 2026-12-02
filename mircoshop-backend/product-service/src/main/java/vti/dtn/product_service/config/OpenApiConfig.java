package vti.dtn.product_service.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * OpenAPI tai /v3/api-docs, Swagger UI tai :8081/swagger-ui.html.
 * Server = "/" (tuong doi) -> "Try it out" goi qua dung host dang mo Swagger (vd gateway :8080),
 * khong phai dia chi noi bo trong mang docker (vd http://product-service:8081).
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI openApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("Product Service API")
                        .version("1.0")
                        .description("CRUD san pham. GET public, ghi can ADMIN."))
                .servers(List.of(new Server().url("/").description("API Gateway (cung origin)")));
    }
}
