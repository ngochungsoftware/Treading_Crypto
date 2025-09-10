package com.ngochungsoftware.treading.service;

import com.ngochungsoftware.treading.domain.OrderType;
import com.ngochungsoftware.treading.modal.Coin;
import com.ngochungsoftware.treading.modal.Order;
import com.ngochungsoftware.treading.modal.OrderItem;
import com.ngochungsoftware.treading.modal.User;

import java.util.List;

public interface OrderService {

    Order createOrder(User user, OrderItem orderItem, OrderType orderType);

    Order getOrderById(Long orderId) throws Exception;

    List<Order> getAllOrderOfUser(Long userId, OrderType orderType, String assetSymbol);

    Order processOrder(Coin coin, double quantity, OrderType orderType, User user) throws Exception;


}
