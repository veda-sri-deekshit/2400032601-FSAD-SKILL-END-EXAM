package com.klef.fsad.exam.controller;

import com.klef.fsad.exam.model.Delivery;
import com.klef.fsad.exam.service.DeliveryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/delivery")
public class DeliveryController {

    @Autowired
    private DeliveryService service;

    @PostMapping("/add")
    public String addDelivery(@RequestBody Delivery delivery) {
        return service.addDelivery(delivery);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteDelivery(@PathVariable Long id) {
        return service.deleteDelivery(id);
    }

    @GetMapping("/all")
    public List<Delivery> getAllDeliveries() {
        return service.getAllDeliveries();
    }

    @GetMapping("/{id}")
    public Delivery getDeliveryById(@PathVariable Long id) {
        return service.getDeliveryById(id);
    }

    @PutMapping("/update-status/{id}")
    public String updateDeliveryStatus(@PathVariable Long id, @RequestParam String status) {
        return service.updateDeliveryStatus(id, status);
    }

    @PutMapping("/update")
    public String updateDelivery(@RequestBody Delivery delivery) {
        return service.updateDelivery(delivery);
    }
}
