package com.xinda.management;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.oauth2.client.AuthorizedClientServiceOAuth2AuthorizedClientManager;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClientManager;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClientProviderBuilder;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClientService;
import org.springframework.security.oauth2.client.registration.ClientRegistrationRepository;
import org.springframework.security.oauth2.client.web.client.OAuth2ClientHttpRequestInterceptor;
import org.springframework.security.oauth2.client.web.client.RequestAttributePrincipalResolver;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.client.RestClient;
import static org.springframework.security.oauth2.client.web.client.RequestAttributeClientRegistrationIdResolver.clientRegistrationId;
import static org.springframework.security.oauth2.client.web.client.RequestAttributePrincipalResolver.principal;

@Configuration(
        proxyBeanMethods = false)
public class InventoryClientConfig {

    @Bean
    SecurityFilterChain managementChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(authorize -> authorize.anyRequest().permitAll());
        return http.build();
    }

    @Bean
    OAuth2AuthorizedClientManager inventoryAuthorizedClientManager(
            ClientRegistrationRepository registrations,
            OAuth2AuthorizedClientService clients
    ) {
        var manager = new AuthorizedClientServiceOAuth2AuthorizedClientManager(
                registrations, clients
        );
        manager.setAuthorizedClientProvider(
                OAuth2AuthorizedClientProviderBuilder.builder()
                        .clientCredentials()
                        .build()
        );
        return manager;
    }

    @Bean
    RestClient inventoryRestClient(
            RestClient.Builder builder,
            @Qualifier("inventoryAuthorizedClientManager") OAuth2AuthorizedClientManager clientManager,
            @Value("${inventory.base-url}") String baseUrl
    ) {
        var oauth = new OAuth2ClientHttpRequestInterceptor(clientManager);
        oauth.setPrincipalResolver(new RequestAttributePrincipalResolver());

        return builder
                .baseUrl(baseUrl)
                .requestInterceptor(oauth)
                .defaultRequest(request -> request
                        .attributes(clientRegistrationId("inventory"))
                        .attributes(principal("management-service")))
                .build();
    }
}
