package com.fulbo.backend.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Player {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int matchesPlayed;
    private int matchesWon;
    private int matchesLose;
    private String position;        //QUE SEA UN ENUM ARQUERO - DEFENSOR - DELANTERO



    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY, mappedBy = "playerFrom")
    @JsonIgnore
    private Set<Rating> ratings = new LinkedHashSet<>();



    //----------METODOS----------------------


    @Override
    public String toString() {
        return "Player{" +
                "id=" + id +
                ", matchesPlayed=" + matchesPlayed +
                ", matchesWon=" + matchesWon +
                ", matchesLose=" + matchesLose +
                ", position='" + position + '\'' +
                '}';
    }
}
