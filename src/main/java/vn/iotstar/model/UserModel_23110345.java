package vn.iotstar.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserModel_23110345 {
    private String username;
    private String password;
    private String phone;
    private String confirmPassword;
    private String fullname;
    private String email;
    private Boolean admin;
    private Boolean active;
    private String images;
}
