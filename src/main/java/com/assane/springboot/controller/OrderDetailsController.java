package com.assane.springboot.controller;

import com.assane.springboot.model.OrderDetails;
import com.assane.springboot.service.OrderDetailsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/order-details")
@RequiredArgsConstructor
public class OrderDetailsController {

    private final OrderDetailsService orderDetailsService;

    @GetMapping
    public List<OrderDetails> findAll() {
        return orderDetailsService.findAll();
    }

    @GetMapping("/{id}")
    public OrderDetails findById(@PathVariable("id") Long id) {
        return orderDetailsService.findById(id);
    }

    @GetMapping("/by-order/{orderId}")
    public List<OrderDetails> findByOrder(@PathVariable("orderId") Long orderId) {
        return orderDetailsService.findByOrder(orderId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OrderDetails create(@RequestBody OrderDetails details) {
        return orderDetailsService.create(details);
    }

    @PutMapping("/{id}")
    public OrderDetails update(@PathVariable("id") Long id, @RequestBody OrderDetails details) {
        return orderDetailsService.update(id, details);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable("id") Long id) {
        orderDetailsService.delete(id);
    }
}
