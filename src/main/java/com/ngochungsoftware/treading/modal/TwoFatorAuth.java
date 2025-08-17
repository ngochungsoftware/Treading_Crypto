package com.ngochungsoftware.treading.modal;

import com.ngochungsoftware.treading.domain.VerificationType;
import lombok.Data;

@Data
public class TwoFatorAuth {

    private boolean isEnabled;
    private VerificationType verificationType;

}
