package carlos.oliveira.btg_teste.repository;

import carlos.oliveira.btg_teste.controller.dto.OrderResponse;
import carlos.oliveira.btg_teste.entity.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface OrderRepository extends MongoRepository<Order, Long> {
    Page<Order> findAllByCustomerId(Long customerId, PageRequest pageRequest);
}
