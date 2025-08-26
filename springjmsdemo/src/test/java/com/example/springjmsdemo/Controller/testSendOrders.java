package com.example.springjmsdemo.Controller;

import java.util.List;

import org.apache.camel.ProducerTemplate;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;

import com.example.springjmsdemo.controller.ProducerController;
import com.example.springjmsdemo.model.Orders;

@WebMvcTest
public class testSendOrders {
    @Mock
    private ProducerTemplate producerTemplate;

    @InjectMocks
    private ProducerController producerController;

    @Test
    public void testTestorders(){
        Orders o1 = new Orders(1, "Television", 45000);
        Orders o2 = new Orders(2, "Air conditioner", 35000);

        List<Orders> orders = List.of(o1,o2);

    }
}
