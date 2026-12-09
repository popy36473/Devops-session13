package ra.demo.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "categories")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class Category {
    @Id
    @Column(name = "cate_id",length = 30)
    private String cateId;

    @Column(name = "cate_name",length = 100,nullable = false,unique = true)
    private String cateName;

    @OneToMany(mappedBy = "category")
    private List<Product> products;

}
