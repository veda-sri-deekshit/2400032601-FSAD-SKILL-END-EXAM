package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Delivery;
import java.util.List;

public interface DeliveryService {
    String addDelivery(Delivery delivery);
    String deleteDelivery(Long id);
    List<Delivery> getAllDeliveries();
    Delivery getDeliveryById(Long id);
    String updateDeliveryStatus(Long id, String status);
    String updateDelivery(Delivery delivery);
}
