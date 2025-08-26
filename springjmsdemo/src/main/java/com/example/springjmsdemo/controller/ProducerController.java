package com.example.springjmsdemo.controller;

import java.util.List;

import org.apache.camel.ProducerTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.springjmsdemo.model.Orders;

@RestController
public class ProducerController {
    
    // @Autowired
    // private JmsTemplate jmsTemplate;

    // private String queue = "demo";

    // @PostMapping("/orders")
    // public ResponseEntity<String> postOrders(@RequestBody Orders orders){
    //     jmsTemplate.convertAndSend(queue,orders);
    //     return ResponseEntity.ok("Order send to Activemq");
    // }

    @Autowired
    private ProducerTemplate producerTemplate;

    @PostMapping("/orders")
    public String sendOrders(@RequestBody List<Orders> orders){
        producerTemplate.sendBody("direct:submitorder",orders);
        return "Orders sent to queue";
    }

}
