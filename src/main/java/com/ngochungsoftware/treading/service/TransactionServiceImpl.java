package com.ngochungsoftware.treading.service;

import com.ngochungsoftware.treading.domain.WalletTransactionType;
import com.ngochungsoftware.treading.modal.Wallet;
import com.ngochungsoftware.treading.modal.WalletTransaction;
import com.ngochungsoftware.treading.repository.WalletTransactionRepository;
import lombok.Builder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class TransactionServiceImpl implements TransactionService{

    @Autowired
    private WalletService walletService;

    @Autowired
    private WalletTransactionRepository walletTransactionRepository;



    @Override
    public List<WalletTransaction> getTransactionsByWallet(Wallet wallet) {
        return walletTransactionRepository.findAll();
    }

    @Override
    public void addTransaction(Wallet wallet,WalletTransaction walletTransaction) {
        walletTransaction.setWallet(wallet);
        walletTransactionRepository.save(walletTransaction);
    }

    @Override
    public WalletTransaction createTransaction(Wallet userWallet, WalletTransactionType walletTransactionType,
                                               String tId, String purpose, LocalDateTime date, Long amount) {
        WalletTransaction walletTransaction = new WalletTransaction();
        walletTransaction.setWallet(userWallet);
        walletTransaction.setType(walletTransactionType);
        walletTransaction.setAmount(amount);
        walletTransaction.setPurpose(purpose);
        walletTransaction.setTransferId(tId);
        walletTransaction.setDate(LocalDate.from(date));

        return walletTransactionRepository.save(walletTransaction);
    }

}
