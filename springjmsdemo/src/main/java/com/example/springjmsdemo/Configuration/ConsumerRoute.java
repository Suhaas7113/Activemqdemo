package com.example.springjmsdemo.Configuration;

import java.util.List;

import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.model.dataformat.JsonLibrary;
import org.springframework.stereotype.Component;

import com.example.springjmsdemo.controller.OrderProcessor;

@Component
public class ConsumerRoute extends RouteBuilder{
    @Override
    public void configure() throws Exception{
        from("activemq:queue:orders")
        .unmarshal().json(JsonLibrary.Jackson,List.class)
        .bean(OrderProcessor.class);
    }
}
