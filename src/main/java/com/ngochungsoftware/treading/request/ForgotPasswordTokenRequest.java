package com.ngochungsoftware.treading.request;


import com.ngochungsoftware.treading.domain.VerificationType;
import lombok.Data;

@Data
public class ForgotPasswordTokenRequest {
    private String sendTo;
    private VerificationType verificationType;
}
