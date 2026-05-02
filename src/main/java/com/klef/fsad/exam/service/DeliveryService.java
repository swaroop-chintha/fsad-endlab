package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Delivery;
import com.klef.fsad.exam.repository.DeliveryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DeliveryService {

    @Autowired
    private DeliveryRepository deliveryRepository;

    // Add a new Delivery
    public Delivery addDelivery(Delivery delivery) {
        return deliveryRepository.save(delivery);
    }

    // Delete a Delivery by ID
    public String deleteDelivery(int deliveryId) {
        if (deliveryRepository.existsById(deliveryId)) {
            deliveryRepository.deleteById(deliveryId);
            return "Delivery with ID " + deliveryId + " deleted successfully.";
        } else {
            return "Delivery with ID " + deliveryId + " not found.";
        }
    }
}
