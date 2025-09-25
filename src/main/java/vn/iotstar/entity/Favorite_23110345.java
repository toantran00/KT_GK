package vn.iotstar.entity;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Favorites")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Favorite_23110345 {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Favoriteld")
    private int favoriteld;
    
    @Column(name = "LikedDate")
    @Temporal(TemporalType.TIMESTAMP)
    private Date likedDate;
    
    @Column(name = "Videold")
    private String videold;
    
    @Column(name = "Username")
    private String username;
    
    @ManyToOne
    @JoinColumn(name = "Username", insertable = false, updatable = false)
    private User_23110345 user;
    
    @ManyToOne
    @JoinColumn(name = "Videold", insertable = false, updatable = false)
    private Video_23110345 video;
}