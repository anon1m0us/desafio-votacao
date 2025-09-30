package com.example.votacao.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Random;

@RestController
@RequestMapping("/api/v1/valida-cpf")
public class CpfController {
    private final Random rnd = new Random();

    @GetMapping("/{cpf}")
    public ResponseEntity<?> valida(@PathVariable String cpf) {
        String digits = cpf.replaceAll("\\D", "");
        if (digits.length() != 11) return ResponseEntity.notFound().build();
        // Randomly decide
        boolean able = rnd.nextBoolean();
        if (!able && rnd.nextInt(20)==0) { // rare 404 from external
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(Map.of("status", able ? "ABLE_TO_VOTE" : "UNABLE_TO_VOTE"));
    }
}
