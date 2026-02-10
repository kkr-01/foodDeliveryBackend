package com.example.food_delivery_backend.service.impl;

import com.example.food_delivery_backend.dto.OrderItemResponse;
import com.example.food_delivery_backend.dto.OrderResponse;
import com.example.food_delivery_backend.entity.*;
import com.example.food_delivery_backend.repository.CartRepository;
import com.example.food_delivery_backend.repository.OrderRepository;
import com.example.food_delivery_backend.repository.UserRepository;
import com.example.food_delivery_backend.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
    private final UserRepository userRepository;
    private final CartRepository cartRepository;
    private final OrderRepository orderRepository;

    @Override
    public OrderResponse placeOrder(String email) {
        User user =  userRepository.findByEmail(email).orElseThrow();
        Cart cart = cartRepository.findByUser(user).orElseGet(() -> cartRepository.save(Cart.builder().user(user).build()));
        if (cart.getItems().isEmpty()) {
            throw new RuntimeException("Cannot place order. Cart is empty.");
        }

        double total = 0;
        Order order = Order.builder()
                .user(user)
                .status(OrderStatus.PLACED)
                .build();
        for (CartItem ci : cart.getItems()){
            total += ci.getMenuItem().getPrice() * ci.getQuantity();
            order.getItems().add(
                    OrderItem.builder()
                            .order(order)
                            .menuItemId(ci.getMenuItem().getId())
                            .menuItemName(ci.getMenuItem().getName())
                            .price(ci.getMenuItem().getPrice())
                            .quantity(ci.getQuantity())
                            .build()
            );
        }

        order.setTotalAmount(total);
        Order saved = orderRepository.save(order);

        cart.getItems().clear();
        cartRepository.save(cart);

        return  mapToOrderResponse(saved);
    }

    private OrderResponse mapToOrderResponse(Order order) {

        List<OrderItemResponse> itemResponses =
                order.getItems()
                        .stream()
                        .map(item -> new OrderItemResponse(
                                item.getMenuItemName(),
                                item.getPrice(),
                                item.getQuantity()
                        ))
                        .toList();

        return new OrderResponse(
                order.getId(),
                order.getTotalAmount(),
                order.getStatus(),
                itemResponses
        );
    }

}
