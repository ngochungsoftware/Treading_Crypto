package com.ngochungsoftware.treading.repository;

import com.ngochungsoftware.treading.modal.Order;
import com.ngochungsoftware.treading.modal.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByUserId(Long userId);

    Long user(User user);
}
