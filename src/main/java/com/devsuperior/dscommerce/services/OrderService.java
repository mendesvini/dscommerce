package com.devsuperior.dscommerce.services;

import com.devsuperior.dscommerce.dto.OrdemItemDto;
import com.devsuperior.dscommerce.dto.OrderDto;
import com.devsuperior.dscommerce.entities.OrdemItem;
import com.devsuperior.dscommerce.entities.Order;
import com.devsuperior.dscommerce.entities.OrderStatus;
import com.devsuperior.dscommerce.entities.Product;
import com.devsuperior.dscommerce.repositories.OrderRepository;
import com.devsuperior.dscommerce.repositories.ProductRepository;
import com.devsuperior.dscommerce.services.excepitons.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final UserService userService;
    private final ProductRepository productRepository;
    private final AuthService authService;

    public OrderService(OrderRepository orderRepository, UserService userService, ProductRepository productRepository, AuthService authService) {
        this.orderRepository = orderRepository;
        this.userService = userService;
        this.productRepository = productRepository;
        this.authService = authService;
    }

    @Transactional(readOnly = true)
    public OrderDto findOrderById(Long id){
        Order order = orderRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Order not found"));
        authService.validadeAdm(order.getClient().getId());
        return new OrderDto(order);
    }

    @Transactional
    public OrderDto saveOrder(OrderDto orderDto){
        Order order = new Order();
        order.setMoment(Instant.now());
        order.setClient(userService.authenticate());
        order.setOrderStatus(OrderStatus.WAITING_PAYMENT);

        for(OrdemItemDto item:orderDto.getItems()){
            Product product = productRepository.findById(item.getProductId()).get();
            OrdemItem ordemItem = new OrdemItem(product,order,item.getQuantity(),product.getPrice());
            order.getOrderItems().add(ordemItem);
        }

        order = orderRepository.save(order);
        return new OrderDto(order);

    }
}
