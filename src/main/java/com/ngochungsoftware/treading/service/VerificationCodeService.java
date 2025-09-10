package com.ngochungsoftware.treading.service;

import com.ngochungsoftware.treading.domain.VerificationType;
import com.ngochungsoftware.treading.modal.User;
import com.ngochungsoftware.treading.modal.VerificationCode;

public interface VerificationCodeService {

    VerificationCode sendVerificationCode(User user, VerificationType verificationType);

    VerificationCode getVerificationCodeById(Long id);

    VerificationCode getVerificationCodeByUser(Long userId);

    void deleteVerificationCodeById(VerificationCode verificationCode);
}
