package com.example.springjmsdemo.Configuration;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class ProducerRoute extends RouteBuilder{
    @Override
    public void configure() throws Exception{
        from("direct:submitorder")
        .marshal().json()
        .to("activemq:queue:orders");
    }
}
