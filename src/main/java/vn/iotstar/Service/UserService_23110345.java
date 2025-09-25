package vn.iotstar.Service;

import java.util.Optional;

import vn.iotstar.entity.User_23110345;
public interface UserService_23110345 {
	User_23110345 authenticate(String email, String password);
    Boolean register(User_23110345 userEntity);
    Optional<User_23110345> findByEmail(String email);
    User_23110345 updateUser(User_23110345 userEntity);
    String generateUsername(String email);
    Optional<User_23110345> findByUsername(String username); // THÊM PHƯƠNG THỨC NÀY

}
