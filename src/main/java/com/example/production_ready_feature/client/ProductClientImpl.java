package com.example.production_ready_feature.client;

import com.example.production_ready_feature.entity.ProductThirdParty;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ProductClientImpl implements ProductClient {

    private final RestClient restClient;

    @Override
    public List<ProductThirdParty> getProductOrderByPrice() {

            return restClient.get()
                    .uri("/orderByPrice")
                    .retrieve()
                    .body(new ParameterizedTypeReference<List<ProductThirdParty>>(){
                    });
        }

    @Override
    public List<ProductThirdParty> getProductOrderById(Integer id) {
        return restClient.get()
                .uri("/specific/{id}",id)
                .retrieve()
                .body(new ParameterizedTypeReference<List<ProductThirdParty>>(){
                });
    }

    @Override
    public void postProduct(ProductThirdParty productThirdParty) {
        restClient.post()
                .uri("/post")
                .body(productThirdParty)
                .retrieve()
                .body(new ParameterizedTypeReference<ProductThirdParty>() {
                });
    }

}
