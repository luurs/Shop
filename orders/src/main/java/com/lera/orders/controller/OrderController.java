package com.lera.orders.controller;

import com.lera.orders.dto.ConfirmPaymentRequest;
import com.lera.orders.dto.CreateOrderResponse;
import com.lera.orders.dto.CreateOrderRequest;
import com.lera.orders.service.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
@AllArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @Operation(
            summary = "Создать заказ",
            description = "Процесс создания заказа (status = 'NEW'), валидации данных, резервирование кол-ва на складе"
    )
    @PostMapping("/create")
    public CreateOrderResponse create(@RequestBody CreateOrderRequest request) {
        var orderId = orderService.createOrder(request.userId(), request.sum(), request.goods());
        return new CreateOrderResponse(orderId);
    }

    @Operation(
            summary = "Подтверждение оплаты",
            description = "Поиск заказа (NEW), валидация оплаты, оплата товара (status = 'PAID') "
    )
    @PostMapping("/confirmPayment")
    public void confirmPayment(@RequestBody ConfirmPaymentRequest request) {
        orderService.confirmPayment(request.orderId(), request.paymentId(), request.sum());
    }
}
