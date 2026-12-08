package hello;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
class CalculatorController {
    @PostMapping("/api/calculate")
    ResponseEntity<Calculation> calculate(@RequestParam String expression) {
        try {
            return ResponseEntity.ok(new Calculation(Calculator.evaluate(expression), null));
        } catch (IllegalArgumentException exception) {
            return ResponseEntity.badRequest().body(new Calculation(null, exception.getMessage()));
        }
    }

    record Calculation(Double result, String error) {
    }
}