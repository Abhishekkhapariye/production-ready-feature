//package com.example.production_ready_feature;
//
//import com.example.production_ready_feature.client.ProductClient;
//import com.example.production_ready_feature.entity.ProductThirdParty;
//import com.example.production_ready_feature.entity.User;
//import com.example.production_ready_feature.service.JwtService;
//import org.junit.jupiter.api.MethodOrderer;
//import org.junit.jupiter.api.Order;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.TestMethodOrder;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//
//import java.math.BigDecimal;
//import java.time.LocalDateTime;
//
//
//@SpringBootTest
//@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
//class ProductionReadyFeatureApplicationTests {
//
//    @Autowired
//    private ProductClient productClient;
//
//    @Autowired
//    public JwtService jwtService;
//
//
////
////    @Test
////    @Order(3)
////    void myTest(){
////        System.out.println(productClient.getProductOrderByPrice());
////    }
////
////    @Test
////    @Order(2)
////    void myTest2(){
////        System.out.println(productClient.getProductOrderById(55));
////    }
////
////    @Test
////    @Order(1)
////    void myTest3(){
////        ProductThirdParty productThirdParty = new ProductThirdParty();
////        productThirdParty.setId(57L);
////        productThirdParty.setTitle("MikiBar");
////        productThirdParty.setSku("munch");
////        productThirdParty.setQuantity(22);
////        productThirdParty.setPrice(BigDecimal.valueOf(25.50));
////        productThirdParty.setCreatedAt(LocalDateTime.now());
////        productThirdParty.setUpdatedAt(LocalDateTime.now());
////       productClient.postProduct(productThirdParty);
////    }
//
//    @Test
//    void jwtTest(){
//        User user = new User(3,"Abhishek","admin","abhi@123");
//       String token = jwtService.generateAccessToken(user);
//        System.out.println(token);
//
//
//    }
//
//}
