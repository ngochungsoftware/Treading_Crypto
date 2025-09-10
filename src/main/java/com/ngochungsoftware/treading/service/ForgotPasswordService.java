package com.ngochungsoftware.treading.service;

import com.ngochungsoftware.treading.domain.VerificationType;
import com.ngochungsoftware.treading.modal.ForgotPasswordToken;
import com.ngochungsoftware.treading.modal.User;

public interface ForgotPasswordService {

    ForgotPasswordToken createToken(User user, String id, String otp, VerificationType verificationType, String sendTo);

    ForgotPasswordToken findById(String id);

    ForgotPasswordToken findByUser(Long userId);

    void deleteToken(ForgotPasswordToken token);

}
