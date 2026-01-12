package com.alten.back.services;

import com.alten.back.dto.OrderRequest;
import com.alten.back.entities.Order;
import com.alten.back.entities.OrderItem;
import com.alten.back.entities.Product;
import com.alten.back.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;

    public List<Order> getOrderByClientId(Long clientId) {
        return orderRepository.findByClientId(clientId);
    }
    public Order createOrder(OrderRequest request) {

        Order order = new Order();
        order.setClientId(request.getClientId());
        order.setRestaurantId(request.getRestaurantId());
        order.setTypeCommande(request.getTypeCommande());
        order.setTotal(request.getTotal());
        order.setStatut("EN_ATTENTE");
        order.setCodeCommande(UUID.randomUUID().toString().substring(0,8));

        // Address
        order.setFullName(request.getAddress().getFullName());
        order.setPhone(request.getAddress().getPhone());
        order.setCity(request.getAddress().getCity());
        order.setStreet(request.getAddress().getStreet());
        // Items
        List<OrderItem> items = request.getItems().stream().map(i -> {
            OrderItem item = new OrderItem();
            item.setProductId(i.getProductId());
            item.setQuantity(i.getQuantity());
            item.setPrice(i.getPrice());
            item.setName(i.getName());
            item.setTotalLine(i.getQuantity() * i.getPrice());
            item.setOrder(order);
            return item;
        }).toList();

       order.setItems(items);
       return orderRepository.save(order);
    }
}

