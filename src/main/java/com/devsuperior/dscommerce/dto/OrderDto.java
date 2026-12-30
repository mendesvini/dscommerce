package com.devsuperior.dscommerce.dto;

import com.devsuperior.dscommerce.entities.OrdemItem;
import com.devsuperior.dscommerce.entities.Order;
import com.devsuperior.dscommerce.entities.OrderStatus;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;

public class OrderDto {
    private Long id;
    private Instant moment;
    private OrderStatus orderStatus;

    private ClientDto clientDto;
    private PaymentDto paymentDto;
    private Set<OrdemItemDto> items =  new HashSet<>();

    public OrderDto(Long id, Instant moment, OrderStatus orderStatus, ClientDto clientDto, PaymentDto paymentDto) {
        this.id = id;
        this.moment = moment;
        this.orderStatus = orderStatus;
        this.clientDto = clientDto;
        this.paymentDto = paymentDto;
    }

    public OrderDto (Order order) {
        this.id = order.getId();
        this.moment = order.getMoment();
        this.orderStatus = order.getOrderStatus();
        this.clientDto = new ClientDto(order.getClient());
        this.paymentDto = (order.getPayment() != null) ? new PaymentDto(order.getPayment()) : null;
        for(OrdemItem orders : order.getOrderItems()){
            items.add(new OrdemItemDto(orders));
        }
    }

    public OrderDto() {}

    public Long getId() {
        return id;
    }

    public Instant getMoment() {
        return moment;
    }

    public OrderStatus getOrderStatus() {
        return orderStatus;
    }

    public ClientDto getClientDto() {
        return clientDto;
    }

    public PaymentDto getPaymentDto() {
        return paymentDto;
    }

    public Set<OrdemItemDto> getItems   () {
        return items;
    }

    public Double getTotal(){
        double total=0;
        for(OrdemItemDto ordemItem : items){
            total+=ordemItem.getSubTotal();
        }

        return total;
    }
}
