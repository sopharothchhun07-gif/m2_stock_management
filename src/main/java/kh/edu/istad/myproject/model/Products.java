package kh.edu.istad.myproject.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@Entity
@Table(name = "product")
public class Products {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 100)
    private String name;

    @Column(length = 100, nullable = false)
    private String username;

    @Column(length = 50, nullable = false)
    private String password;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;
}