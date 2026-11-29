package com.example.production_ready_feature.client;

import com.example.production_ready_feature.entity.ProductThirdParty;

import java.util.List;


public interface ProductClient {

    public List<ProductThirdParty> getProductOrderByPrice();

    public List<ProductThirdParty> getProductOrderById(Integer id);

    public void postProduct(ProductThirdParty productThirdParty);
}
