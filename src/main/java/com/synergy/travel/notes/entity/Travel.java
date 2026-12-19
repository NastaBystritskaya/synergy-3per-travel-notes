package com.synergy.travel.notes.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Table(name = "travels")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Travel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_name", nullable = false)
    private String userName;

    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "latitude", precision = 10, scale = 7)
    private Double latitude;

    @Column(name = "longitude", precision = 11, scale = 7)
    private Double longitude;

    @Column(name = "image_url", columnDefinition = "VARCHAR(500)")
    private String imageUrl;

    @Column(name = "cost")
    private Double cost;

    @Column(name = "date_created")
    private LocalDate dateCreated = LocalDate.now();
}
