package com.example.asyncdemo.util;

import org.slf4j.MDC;

import java.util.UUID;

public class TraceIdUtil {

    private static final String TRACE_ID = "traceId";

    public static String init() {
        String id = UUID.randomUUID().toString();
        MDC.put(TRACE_ID, id);
        return id;
    }

    public static void set(String id) {
        MDC.put(TRACE_ID, id);
    }
}
