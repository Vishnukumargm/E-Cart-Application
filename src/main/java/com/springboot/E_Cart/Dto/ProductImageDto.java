package com.springboot.E_Cart.Dto;

public class ProductImageDto {
    private String url;

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public ProductImageDto(String url) {
        super();
        this.url = url;
    }

}
