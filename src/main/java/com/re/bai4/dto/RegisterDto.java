package com.re.bai4.dto;

import com.re.bai4.validator.FieldMatch;
import jakarta.validation.constraints.NotBlank;

@FieldMatch(first = "password", second = "confirmPassword", message = "Mật khẩu không trùng khớp")
public class RegisterDto {
    @NotBlank(message = "Không bỏ trống username")
    private String userName;

    @NotBlank(message = "Không bỏ trống mật khẩu")
    private String password;

    @NotBlank(message = "Vui lòng xác nhận mật khẩu")
    private String confirmPassword;

    public RegisterDto() {
    }

    public RegisterDto(String userName, String password, String confirmPassword) {
        this.userName = userName;
        this.password = password;
        this.confirmPassword = confirmPassword;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }
}
