package com.learning.PgFinder.entity;

import com.learning.PgFinder.entity.type.RoomType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private RoomType roomType;
    private Long price;

    @ManyToOne
    @JoinColumn(name = "pg_id")
    private Pg pg;
}
