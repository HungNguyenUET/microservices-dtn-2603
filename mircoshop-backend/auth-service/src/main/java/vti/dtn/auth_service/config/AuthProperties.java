package vti.dtn.auth_service.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.List;

@ConfigurationProperties(prefix = "microshop.auth")
public record AuthProperties(
        String issuer,
        List<String> adminGithubLogins,
        GatewayClient gateway,
        ServiceClient orderService,
        boolean demoUsers) {

    public record GatewayClient(String clientId, String clientSecret, String redirectUri, String postLogoutRedirectUri) {
    }

    public record ServiceClient(String clientId, String clientSecret) {
    }

}
