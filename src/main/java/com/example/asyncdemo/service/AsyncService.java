package com.example.asyncdemo.service;

import com.example.asyncdemo.client.DemoRestClient1;
import com.example.asyncdemo.client.DemoRestClient2;
import com.example.asyncdemo.repository.UserRepository;
import com.example.asyncdemo.util.TraceIdUtil;
import org.springframework.stereotype.Service;

import java.util.concurrent.StructuredTaskScope;

@Service
public class AsyncService {

    private final DemoRestClient1 client1;
    private final DemoRestClient2 client2;
    private final UserRepository repository;

    public AsyncService(DemoRestClient1 client1,
                        DemoRestClient2 client2,
                        UserRepository repository) {
        this.client1 = client1;
        this.client2 = client2;
        this.repository = repository;
    }

    public String fetchAllData() throws Exception {
        String traceId = TraceIdUtil.init();

        try (var scope = new StructuredTaskScope.ShutdownOnFailure()) {

            var posts = scope.fork(() -> {
                TraceIdUtil.set(traceId);
                return client1.getPosts().length;
            });

            var usersApi = scope.fork(() -> {
                TraceIdUtil.set(traceId);
                return client2.getUsers().length;
            });

            var usersDb = scope.fork(() -> {
                TraceIdUtil.set(traceId);
                return repository.findAll().count().block();
            });

            scope.join();
            return "posts=" + posts.resultNow()
                    + ", usersApi=" + usersApi.resultNow()
                    + ", usersDb=" + usersDb.resultNow();
        }
    }
}
