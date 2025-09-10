package com.ngochungsoftware.treading.service;

import com.ngochungsoftware.treading.modal.Order;
import com.ngochungsoftware.treading.modal.User;
import com.ngochungsoftware.treading.modal.Wallet;

public interface WalletService {

    Wallet getUserWallet(User user);

    Wallet addBalance(Wallet wallet, Long money);

    Wallet findWalletById(Long id) throws Exception;

    Wallet walletToWalletTransfer(User sender, Wallet receiverWallet, Long amount) throws Exception;

    Wallet payOrderPayment(Order order, User user) throws Exception;
}
