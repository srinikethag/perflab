package com.perflab.perflab.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BlockingController {

    @GetMapping("/block")
    public String block(@RequestParam(defaultValue = "100") long delayMs) throws InterruptedException {
        Thread.sleep(delayMs);
        return "OK";
    }

    @GetMapping("/cpu")
    public String cpu(@RequestParam(defaultValue = "100") long durationMs) {
        long end = System.nanoTime() + durationMs * 1_000_000;

        long x = 0;
        while (System.nanoTime() < end) {
            x += 1; // prevent JIT elimination
        }

        return "CPU done " + x;
    }

    @GetMapping("/cpu2")
    public String cpu2() {
        long x = 0;
        for (long i = 0; i < 500_000_000L; i++) {
            x += i;
        }
        return "done " + x;
    }
}
