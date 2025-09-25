package vn.iotstar.entity;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User_23110345 {
    
    @Id
    @Column(name = "Username")
    private String username;
    
    @Column(name = "Password")
    private String password;
    
    @Column(name = "Phone")
    private String phone;
    
    @Column(name = "Fullname")
    private String fullname;
    
    @Column(name = "Email")
    private String email;
    
    @Column(name = "Admin")
    private Boolean admin;
    
    @Column(name = "Active")
    private Boolean active;
    
    @Column(name = "Images")
    private String images;
    
    @OneToMany(mappedBy = "user")
    private List<Favorite_23110345> favorites;
    
    @OneToMany(mappedBy = "user")
    private List<Share_23110345> shares;
}

