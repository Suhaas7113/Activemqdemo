package com.example.springjmsdemo.controller;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.springjmsdemo.model.Orders;

@Component
public class OrderProcessor {
    public void process(List<Orders> orders){
        System.out.println("Received message from queue : "+orders);
    }
}
