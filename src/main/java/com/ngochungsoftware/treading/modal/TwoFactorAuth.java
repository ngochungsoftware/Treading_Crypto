package com.ngochungsoftware.treading.modal;

import com.ngochungsoftware.treading.domain.VerificationType;
import lombok.Data;

@Data
public class TwoFactorAuth {

    private boolean isEnabled;
    private VerificationType sendTo;

}
