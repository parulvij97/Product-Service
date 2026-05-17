package dev.parul.productservice.configurations;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class ApplicationConfiguration {

    @Bean(name = "loadBalancedRestTemplate")
    @LoadBalanced
    // we added this annotation while doing eureka-client
    public RestTemplate restTemplate(){
        return new RestTemplate();
    }
    @Bean(name = "normalRestTemplate")
    public RestTemplate normalRestTemplate() {
        return new RestTemplate();
    }
}
