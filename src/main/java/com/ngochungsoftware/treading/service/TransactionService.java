package com.ngochungsoftware.treading.service;

import com.ngochungsoftware.treading.domain.WalletTransactionType;
import com.ngochungsoftware.treading.modal.Wallet;
import com.ngochungsoftware.treading.modal.WalletTransaction;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface TransactionService {

    List<WalletTransaction> getTransactionsByWallet(Wallet wallet);

    void addTransaction(Wallet wallet ,WalletTransaction walletTransaction);

    WalletTransaction createTransaction(Wallet userWallet, WalletTransactionType walletTransactionType, String tId, String purpose, LocalDateTime date, Long amount);
}
