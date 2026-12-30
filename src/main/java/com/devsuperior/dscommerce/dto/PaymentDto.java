package com.devsuperior.dscommerce.dto;

import com.devsuperior.dscommerce.entities.Payment;

import java.time.Instant;

public class PaymentDto {

    private Long id;
    private Instant moment;

    public PaymentDto(Long id, Instant moment) {
        this.id = id;
        this.moment = moment;
    }

    public PaymentDto(Payment payment) {
        id=payment.getId();
        moment=payment.getMoment();
    }

    public PaymentDto() {}

    public Long getId() {
        return id;
    }

    public Instant getMoment() {
        return moment;
    }
}
