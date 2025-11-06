package org.example.demo_graphql.repository;

import org.example.demo_graphql.entities.Centre;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CentreRepository extends JpaRepository<Centre, Long> {
}
