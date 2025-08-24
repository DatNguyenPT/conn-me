package com.datnguyen.erp.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CreateLink {
    @NotBlank(message = "Email cannot be empty")
    @Email(message = "Invalid Email")
    private String email;

    private String facebookLink;

    private String instagramLink;
}
