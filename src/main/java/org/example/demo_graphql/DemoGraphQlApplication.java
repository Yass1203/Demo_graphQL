package org.example.demo_graphql;

import graphql.GraphQL;
import org.example.demo_graphql.entities.Centre;
import org.example.demo_graphql.entities.Etudiant;
import org.example.demo_graphql.entities.Genre;
import org.example.demo_graphql.repository.CentreRepository;
import org.example.demo_graphql.repository.EtudiantRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DemoGraphQlApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoGraphQlApplication.class, args);
    }

    @Bean
    public CommandLineRunner commandLineRunner(EtudiantRepository etudiantRepository, CentreRepository centreRepository)
    {
        return args -> {
            Centre centre1= Centre.builder()
                    .nom("Maarif").adresse("Biranzarane").build();
            centreRepository.save(centre1);
            Centre centre2=Centre.builder()
                    .nom("Oranges").adresse("Oulfa").build();
            centreRepository.save(centre2);
            Etudiant et1= Etudiant.builder()
                    .nom("Adnani").prenom("Brahim").genre(Genre.HOMME)
                    .centre(centre1).build();
            etudiantRepository.save(et1);
        };
    }
}
