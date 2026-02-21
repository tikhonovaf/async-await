package com.example.asyncdemo.controller;

import com.example.asyncdemo.service.AsyncService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

    private final AsyncService asyncService;

    public DemoController(AsyncService asyncService) {
        this.asyncService = asyncService;
    }

    @GetMapping("/all-data")
    public String allData() throws Exception {
        return asyncService.fetchAllData();
    }
}
