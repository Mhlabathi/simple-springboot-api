package com.mhlabathi.OEAPITask;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/v1")
public class ConvertEndpointInput {

    @PostMapping("/oeexample")
    public ResponseEntity<Map<String, List<Character>>> getString(@RequestBody InputRequest request) {
        String input = request.getData();

        if (input == null || input.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        char[] sorted = sortInput(input);

        List<Character> charList = new ArrayList<>();
        for (char c : sorted) {
            charList.add(c);
        }

        Map<String, List<Character>> response = new HashMap<>();
        response.put("word", charList);

        return ResponseEntity.ok(response);
    }

    private char[] sortInput(String input) {
        input = input.toLowerCase();
        char[] charArray = input.toCharArray();

        Arrays.sort(charArray);

        return charArray;
    }
}
