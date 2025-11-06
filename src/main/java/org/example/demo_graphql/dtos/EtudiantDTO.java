package org.example.demo_graphql.dtos;

import org.example.demo_graphql.entities.Genre;

public record EtudiantDTO (
        String nom,
        String prenom,
        Genre genre,
        Long centreId
){  }
