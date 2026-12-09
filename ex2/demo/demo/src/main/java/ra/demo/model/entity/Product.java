package ra.demo.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "products")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class Product {
    @Id
    @Column(name = "product_id",length = 30)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer proId;

    @Column(name = "product_name",length = 100,nullable = false,unique = true)
    private String proName;

    @Column(length = 100)
    private String producer;

    @Column(name = "year_making")
    private Integer yearMaking;

    private LocalDate expiredDate;
    private Double price;

    @ManyToOne
    @JoinColumn(name ="cate_id",referencedColumnName = "cate_id")
    private Category category;
}
