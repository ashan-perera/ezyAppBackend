package lk.jobs.controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/payment")
public class PaymentCallbackController {

    private static final Logger logger = LoggerFactory.getLogger(PaymentCallbackController.class);
    @CrossOrigin(origins = "*")
    @PostMapping("/paymentcallback")
    public ResponseEntity<String> handlePaymentResponse(@RequestBody Map<String, Object> payload) {
        LocalDateTime timestamp = LocalDateTime.now();

        // Log the parsed JSON payload
        logger.info("Received Payment Gateway Response at {}: {}", timestamp, payload);

        return ResponseEntity.ok("Payment Response Received at: " + timestamp + "\nPayload: " + payload);
    }





}
