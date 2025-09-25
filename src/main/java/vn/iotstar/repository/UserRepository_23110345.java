package vn.iotstar.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import vn.iotstar.entity.User_23110345;

public interface UserRepository_23110345 extends JpaRepository<User_23110345, String> {
	 Optional<User_23110345> findByEmail(String email);
	    
	    Optional<User_23110345> findByUsername(String username);
	    
	    @Query("SELECT u FROM User_23110345 u WHERE u.username = :username AND u.password = :password")
	    Optional<User_23110345> findByUsernameAndPassword(@Param("username") String username, @Param("password") String password);
}