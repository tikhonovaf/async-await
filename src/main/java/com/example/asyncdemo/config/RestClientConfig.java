package com.example.asyncdemo.config;

import com.example.asyncdemo.client.DemoRestClient1;
import com.example.asyncdemo.client.DemoRestClient2;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.web.service.invoker.WebClientAdapter;

@Configuration
public class RestClientConfig {

    private HttpServiceProxyFactory factory() {
        WebClient client = WebClient.builder()
                .baseUrl("https://jsonplaceholder.typicode.com")
                .build();
        return HttpServiceProxyFactory.builder(
                WebClientAdapter.forClient(client)).build();
    }

    @Bean
    DemoRestClient1 client1() {
        return factory().createClient(DemoRestClient1.class);
    }

    @Bean
    DemoRestClient2 client2() {
        return factory().createClient(DemoRestClient2.class);
    }
}
