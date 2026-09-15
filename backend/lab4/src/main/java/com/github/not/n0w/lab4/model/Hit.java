package com.github.not.n0w.lab4.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@Entity
@Table(name="hits")
@NoArgsConstructor
@AllArgsConstructor
public class Hit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String userId;
    @Column(columnDefinition = "TEXT")
    private BigDecimal x;
    @Column(columnDefinition = "TEXT")
    private BigDecimal y;
    @Column(columnDefinition = "TEXT")
    private BigDecimal r;
    private Boolean hit;
    private String currentTime;
    private Double executionTime;

    public Hit(Long id, String userId, BigDecimal x, BigDecimal y, BigDecimal r, Boolean hit, String currentTime, Double executionTime) {
        this.x = x;
        this.y = y;
        this.r = r;
        this.hit = hit;
        this.currentTime = currentTime;
        this.executionTime = executionTime;
        this.id = id;
        this.userId = userId;
    }

    @Transient
    private long thread1Id;
    @Transient
    private long thread2Id;
}
