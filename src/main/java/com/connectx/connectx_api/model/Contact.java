package com.connectx.connectx_api.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Contact {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //Quem adicionou
    @ManyToOne
    @JoinColumn(name = "owner_id", nullable = false)
    private User owner;

    //Quem foi adicionado
    @ManyToOne
    @JoinColumn(name = "contact_id", nullable = false)
    private User contact;


    private LocalDate dateAdded;

}
