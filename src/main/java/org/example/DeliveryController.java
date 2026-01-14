package org.example;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/delivery")
public class DeliveryController {

    @PostMapping
    public ResponseEntity<Void> createDelivery(@RequestBody DeliveryRequest request) {
        System.out.println("Delivery created for product "
                + request.productId()
                + " to address "
                + request.address());
        return ResponseEntity.ok().build();
    }
}
