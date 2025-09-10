package com.ngochungsoftware.treading.service;


import com.ngochungsoftware.treading.modal.TwoFactorOTP;
import com.ngochungsoftware.treading.modal.User;

public interface TwoFactorOtpService {

    TwoFactorOTP createTwoFactorOtp(User user, String otp, String jwt);

    TwoFactorOTP findByUser(Long userId);

    TwoFactorOTP findById(String id);

    boolean verifyTwoFactorOTP(TwoFactorOTP twoFactorOTP, String Otp);

    void deleteTwoFactorOTP(TwoFactorOTP twoFactorOTP);

}
