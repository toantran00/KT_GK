package vn.iotstar.entity;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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
@Table(name = "Shares")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Share_23110345 {
    
    @Id
    @Column(name = "Shareld")
    private int shareld;
    
    @Column(name = "Emails")
    private String emails;
    
    @Column(name = "SharedDate")
    @Temporal(TemporalType.TIMESTAMP)
    private Date sharedDate;
    
    @Column(name = "Username")
    private String username;
    
    @Column(name = "Videold")
    private String videold;
    
    @ManyToOne
    @JoinColumn(name = "Username", insertable = false, updatable = false)
    private User_23110345 user;
    
    @ManyToOne
    @JoinColumn(name = "Videold", insertable = false, updatable = false)
    private Video_23110345 video;
}