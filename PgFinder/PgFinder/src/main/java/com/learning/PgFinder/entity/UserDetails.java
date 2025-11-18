package com.learning.PgFinder.entity;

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
public class UserDetails {

    @Id
    private Long id;

    private String email;
    private Integer phoneNumber;

    @OneToOne
    @MapsId
    @JoinColumn(name = "id")
    private Users user;
}
