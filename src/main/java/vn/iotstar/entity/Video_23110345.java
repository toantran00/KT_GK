package vn.iotstar.entity;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Videos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Video_23110345 {
    
    @Id
    @Column(name = "Videold")
    private String videold;
    
    @Column(name = "Title")
    private String title;
    
    @Column(name = "Poster")
    private String poster;
    
    @Column(name = "Views")
    private Integer views;
    
    @Column(name = "Description")
    private String description;
    
    @Column(name = "Active")
    private Boolean active;
    
    @Column(name = "CategoryId")
    private int categoryId;
    
    @ManyToOne
    @JoinColumn(name = "CategoryId", insertable = false, updatable = false)
    private Category_23110345 category;
    
    @OneToMany(mappedBy = "video")
    private List<Favorite_23110345> favorites;
    
    @OneToMany(mappedBy = "video")
    private List<Share_23110345> shares;
}
