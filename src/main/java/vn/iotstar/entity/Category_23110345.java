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
@Table(name = "Category")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Category_23110345 {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CategoryId")
    private int categoryId;
    
    @Column(name = "Categoryname")
    private String categoryname;
    
    @Column(name = "Categorycode")
    private String categorycode;
    
    @Column(name = "Images")
    private String images;
    
    @Column(name = "Status")
    private Boolean status;
    
    @OneToMany(mappedBy = "category")
    private List<Video_23110345> videos;
}
