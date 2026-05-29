package com.micro.ordersconsumer.repository;
import com.micro.ordersconsumer.model.Order;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface OrderRepository extends MongoRepository<Order, String> {
}