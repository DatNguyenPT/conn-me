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
public class CreateQR {
    @NotBlank(message = "Email cannot be empty")
    @Email(message = "Invalid Email")
    private String email;

    @NotBlank(message = "URL cannot be empty")
    private String url;

    @NotBlank(message = "Type cannot be empty")
    private String type; // Facebook, Instagram

    private final String charset = "UTF-8";

    private final int height = 200;

    private final int width = 200;
}
