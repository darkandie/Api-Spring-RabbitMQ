package carlos.oliveira.btg_teste.controller;

import carlos.oliveira.btg_teste.controller.dto.OrderApiResponse;
import carlos.oliveira.btg_teste.controller.dto.OrderResponse;
import carlos.oliveira.btg_teste.controller.dto.PaginationResponse;
import carlos.oliveira.btg_teste.service.OrderService;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/customers/{customerId}/orders")
    public ResponseEntity<OrderApiResponse<OrderResponse>> listOrders(@PathVariable("customerId") Long customerId,
                                                                      @RequestParam(name = "page", defaultValue = "0") Integer page,
                                                                      @RequestParam(name = "pageSize", defaultValue = "10") Integer pageSize) {

        var body = orderService.findAllByCustomerId(customerId, PageRequest.of(page, pageSize));

        return ResponseEntity.ok(new OrderApiResponse<>(
                body.getContent(),
                PaginationResponse.fromPage(body)
        ));
    }
}
