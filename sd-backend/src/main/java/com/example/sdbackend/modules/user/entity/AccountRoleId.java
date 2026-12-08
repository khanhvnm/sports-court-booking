package com.example.sdbackend.modules.user.entity;

import com.example.sdbackend.modules.user.enums.UserRole;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
public class AccountRoleId implements Serializable {

    private UUID account;
    private UserRole role;

}
