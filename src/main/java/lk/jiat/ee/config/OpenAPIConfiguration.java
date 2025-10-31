package lk.jiat.ee.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class OpenAPIConfiguration {

    @Value("${openai.api.url}")
    private String apiURL;

    @Bean
    public RestClient restClient() {
        return RestClient.builder()
                .baseUrl(apiURL)
                .build();
    }

}
