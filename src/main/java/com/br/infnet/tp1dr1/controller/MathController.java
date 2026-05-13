package com.br.infnet.tp1dr1.controller;

import com.br.infnet.tp1dr1.dto.MathResponse;
import com.br.infnet.tp1dr1.dto.PowerResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/math")
public class MathController {

    @RequestMapping(value = "/add", method = {RequestMethod.GET, RequestMethod.POST})
    public MathResponse add(@RequestParam double a, @RequestParam double b) {
        return new MathResponse("addition", a, b, a + b);
    }

    @RequestMapping(value = "/subtract", method = {RequestMethod.GET, RequestMethod.POST})
    public MathResponse subtract(@RequestParam double a, @RequestParam double b) {
        return new MathResponse("subtraction", a, b, a - b);
    }

    @RequestMapping(value = "/multiply", method = {RequestMethod.GET, RequestMethod.POST})
    public MathResponse multiply(@RequestParam double a, @RequestParam double b) {
        return new MathResponse("multiplication", a, b, a * b);
    }

    @RequestMapping(value = "/divide", method = {RequestMethod.GET, RequestMethod.POST})
    public ResponseEntity<?> divide(@RequestParam double a, @RequestParam double b) {
        if (b == 0) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "Division by zero is not allowed"));
        }

        return ResponseEntity.ok(new MathResponse("division", a, b, a / b));
    }

    @RequestMapping(value = "/power", method = {RequestMethod.GET, RequestMethod.POST})
    public PowerResponse power(@RequestParam double base, @RequestParam double exponent) {
        return new PowerResponse("power", base, exponent, Math.pow(base, exponent));
    }
}
