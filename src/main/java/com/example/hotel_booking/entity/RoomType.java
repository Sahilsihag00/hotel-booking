package com.example.hotel_booking.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RoomType {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private double pricepernight;

    @ManyToMany
    @JoinTable(
            name = "roomtype_amenity",
            joinColumns = @JoinColumn(name = "roomtype_id"),
            inverseJoinColumns = @JoinColumn(name = "amenity_id")

    )
    private Set<Amenity> amenities;
}
