package com.ngochungsoftware.treading.modal;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.ngochungsoftware.treading.domain.USER_ROLE;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String fullName;
    private String email;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String password;

    @Embedded
    private TwoFatorAuth twoFatorAuth = new TwoFatorAuth();

    private USER_ROLE role = USER_ROLE.ROLE_CUSTOMER;
}
