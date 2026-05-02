package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Delivery;
import com.klef.fsad.exam.repository.DeliveryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DeliveryServiceImpl implements DeliveryService {

    @Autowired
    private DeliveryRepository repository;

    @Override
    public String addDelivery(Delivery delivery) {
        if (delivery.getId() == null) {
            return "Error: Delivery ID MUST be provided manually and must not be null.";
        }
        repository.save(delivery);
        return "Delivery added successfully with ID: " + delivery.getId();
    }

    @Override
    public String deleteDelivery(Long id) {
        Optional<Delivery> delivery = repository.findById(id);
        if (delivery.isPresent()) {
            repository.deleteById(id);
            return "Delivery deleted successfully with ID: " + id;
        } else {
            return "Error: Delivery with ID " + id + " not found.";
        }
    }

    @Override
    public List<Delivery> getAllDeliveries() {
        return repository.findAll();
    }

    @Override
    public Delivery getDeliveryById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public String updateDeliveryStatus(Long id, String status) {
        Optional<Delivery> optionalDelivery = repository.findById(id);
        if (optionalDelivery.isPresent()) {
            Delivery delivery = optionalDelivery.get();
            delivery.setStatus(status);
            repository.save(delivery);
            return "Delivery status updated successfully for ID: " + id;
        } else {
            return "Error: Delivery with ID " + id + " not found.";
        }
    }

    @Override
    public String updateDelivery(Delivery delivery) {
        if (delivery.getId() == null) {
            return "Error: Delivery ID must not be null for update.";
        }
        if (repository.existsById(delivery.getId())) {
            repository.save(delivery);
            return "Delivery updated successfully with ID: " + delivery.getId();
        } else {
            return "Error: Delivery with ID " + delivery.getId() + " not found.";
        }
    }
}
