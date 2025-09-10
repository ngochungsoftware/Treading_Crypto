package com.ngochungsoftware.treading.service;

import com.ngochungsoftware.treading.domain.VerificationType;
import com.ngochungsoftware.treading.modal.User;
import com.ngochungsoftware.treading.modal.VerificationCode;
import com.ngochungsoftware.treading.repository.VerificationCodeRepository;
import com.ngochungsoftware.treading.utils.OtpUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class VerificationCodeServiceImpl implements VerificationCodeService{

    @Autowired
    private VerificationCodeRepository verificationCodeRepository;

    @Override
    public VerificationCode sendVerificationCode(User user, VerificationType verificationType) {
        VerificationCode verificationCodeSaved = new VerificationCode();
        verificationCodeSaved.setOtp(OtpUtils.generateOtp());
        verificationCodeSaved.setVerificationType(verificationType);
        verificationCodeSaved.setUser(user);
        return verificationCodeRepository.save(verificationCodeSaved);
    }

    @Override
    public VerificationCode getVerificationCodeById(Long id) {
        Optional<VerificationCode> verificationCode = verificationCodeRepository.findById(id);
        if (verificationCode.isPresent()) {
            return verificationCode.get();
        }
        throw new RuntimeException("VerificationCode not found");
    }

    @Override
    public VerificationCode getVerificationCodeByUser(Long userId) {
        return verificationCodeRepository.findByUserId(userId);
    }

    @Override
    public void deleteVerificationCodeById(VerificationCode verificationCode) {
        verificationCodeRepository.delete(verificationCode);
    }
}
