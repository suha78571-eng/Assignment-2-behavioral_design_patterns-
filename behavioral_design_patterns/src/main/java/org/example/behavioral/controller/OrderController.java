package org.example.behavioral.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import jakarta.validation.Valid;
import org.example.behavioral.dto.OrderDto;
import org.example.behavioral.dto.StatusUpdateRequest;
import org.example.behavioral.entity.Order;
import org.example.behavioral.service.OrderService;
import org.example.behavioral.utils.OrderMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @Operation(
            summary = "Place a new order",
            description = "Validates, charges, and places a new order, then notifies subscribers"
    )
    @PostMapping
    public ResponseEntity<OrderDto> placeOrder(
            @Valid @RequestBody OrderDto orderDto) {

        Order order = OrderMapper.toEntity(orderDto);
        Order placed = orderService.placeOrder(order);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(OrderMapper.toDto(placed));
    }

    @Operation(summary = "Retrieve all orders")
    @GetMapping
    public List<OrderDto> getAllOrders() {
        return orderService.getAllOrders()
                .stream()
                .map(OrderMapper::toDto)
                .collect(Collectors.toList());
    }

    @Operation(summary = "Get an order by ID")
    @GetMapping("/{id}")
    public OrderDto getOrderById(
            @Parameter(description = "ID of the order to retrieve")
            @PathVariable Long id) {

        return OrderMapper.toDto(
                orderService.getOrderById(id)
        );
    }

    @Operation(
            summary = "Update an order's status",
            description = "e.g. SHIPPED, CANCELLED"
    )
    @PutMapping("/{id}/status")
    public OrderDto updateStatus(
            @Parameter(description = "ID of the order to update")
            @PathVariable Long id,
            @Valid @RequestBody StatusUpdateRequest request) {

        return OrderMapper.toDto(
                orderService.updateStatus(id, request.getStatus())
        );
    }

    @Operation(summary = "Delete an order by ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrder(
            @Parameter(description = "ID of the order to delete")
            @PathVariable Long id) {

        orderService.deleteOrder(id);

        return ResponseEntity.noContent().build();
    }
}
