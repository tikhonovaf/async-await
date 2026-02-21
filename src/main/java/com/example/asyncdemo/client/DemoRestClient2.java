package com.example.asyncdemo.client;

import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

@HttpExchange("/users")
public interface DemoRestClient2 {
    @GetExchange
    Object[] getUsers();
}
