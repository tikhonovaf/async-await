package com.example.asyncdemo.client;

import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

@HttpExchange("/posts")
public interface DemoRestClient1 {
    @GetExchange
    Object[] getPosts();
}
