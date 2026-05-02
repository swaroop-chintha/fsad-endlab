package com.klef.fsad.exam.controller;

import com.klef.fsad.exam.model.Delivery;
import com.klef.fsad.exam.service.DeliveryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/delivery")
public class DeliveryController {

    @Autowired
    private DeliveryService deliveryService;

    // 1. Add Delivery - POST
    @PostMapping("/add")
    public Delivery addDelivery(@RequestBody Delivery delivery) {
        return deliveryService.addDelivery(delivery);
    }

    // 2. Delete Delivery - DELETE
    @DeleteMapping("/delete/{deliveryId}")
    public String deleteDelivery(@PathVariable int deliveryId) {
        return deliveryService.deleteDelivery(deliveryId);
    }
}
