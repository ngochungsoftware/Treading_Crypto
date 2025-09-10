package com.ngochungsoftware.treading.service;

import com.ngochungsoftware.treading.modal.PaymentDetails;
import com.ngochungsoftware.treading.modal.User;

public interface PaymentDetailsService {

    public PaymentDetails addPaymentDetails(String accountNumber,
                                            String accountHolderName,
                                            String ifsc,
                                            String bankName,
                                            User user);

    public PaymentDetails getUsersPaymentDetails(User user);
}
