package com.tawa.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "kits")
@Data
public class Kit {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    @Column(length = 1000)
    private String description;
    private BigDecimal price;
    private String imageUrl;
    @ElementCollection
    private List<Long> productIds = new ArrayList<>();
}
