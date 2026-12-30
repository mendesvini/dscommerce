package com.devsuperior.dscommerce.dto;

import com.devsuperior.dscommerce.entities.OrdemItem;

public class OrdemItemDto {

    private Long productId;
    private String productName;
    private Integer quantity;
    private Double price;
    private String imgUrl;

    public OrdemItemDto(Long productId, String productName, Integer quantity, Double price, String imgUrl) {
        this.productId = productId;
        this.productName = productName;
        this.quantity = quantity;
        this.price = price;
        this.imgUrl = imgUrl;
    }

    public OrdemItemDto() {
    }

    public OrdemItemDto(OrdemItem ordemItem) {
        this.productId = ordemItem.getProduct().getId();
        this.productName = ordemItem.getProduct().getName();
        this.quantity = ordemItem.getQuantity();
        this.price = ordemItem.getPrice();
        this.imgUrl = ordemItem.getProduct().getImgUrl();
    }

    public Long getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public Double getPrice() {
        return price;
    }

    public String getImgUrl() {
        return imgUrl;
    }

    public Double getSubTotal() {
        return price * quantity;
    }
}
