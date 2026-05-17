package dev.parul.productservice.commons;

import dev.parul.productservice.dtos.UserDto;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;



@Component
public class AuthenticationCommons {
    private RestTemplate restTemplate;
    public AuthenticationCommons(@Qualifier("loadBalancedRestTemplate") RestTemplate restTemplate){
        this.restTemplate = restTemplate;
    }
    public UserDto validateToken(String token){
        if(token==null){
            return null;
        }

        HttpHeaders headers=new HttpHeaders();
        headers.set("Authorization",token);

        HttpEntity<String> entity=new HttpEntity<>(headers);
        // use exchange method to make the request with the headers
        ResponseEntity<UserDto> response=restTemplate.exchange("http://UserService/users/validate", HttpMethod.POST,entity,UserDto.class);
        return response.getBody();

    }}
/*
// did this before eureka client introduced while checking login credentials
public class AuthenticationCommons {
    private RestTemplate restTemplate;
    public AuthenticationCommons(RestTemplate restTemplate){
        this.restTemplate = restTemplate;
    }
    public UserDto validateToken(String token){
        if(token==null){
            return null;
        }

        HttpHeaders headers=new HttpHeaders();
        headers.set("Authorization",token);

        HttpEntity<String> entity=new HttpEntity<>(headers);
        // use exchange method to make the request with the headers
        ResponseEntity<UserDto> response=restTemplate.exchange("http://localhost:9000/users/validate", HttpMethod.POST,entity,UserDto.class);
        return response.getBody();

    }}
 */

// Because we have added @LoadBalanced on top of the resttemplate so rest template will go internally to service discovery fetch the list and hit any server from it
