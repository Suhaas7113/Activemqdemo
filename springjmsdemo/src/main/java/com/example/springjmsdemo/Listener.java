// package com.example.springjmsdemo;

// import org.springframework.jms.annotation.JmsListener;
// import org.springframework.stereotype.Component;

// import com.example.springjmsdemo.model.Orders;

// @Component
// public class Listener {
//     @JmsListener(destination = "demo", containerFactory = "jmsListenerContainerFactory")
//     public void receiveOrder(Orders order){
//         System.out.println("Order details received : "+ order);
//     }
// }
