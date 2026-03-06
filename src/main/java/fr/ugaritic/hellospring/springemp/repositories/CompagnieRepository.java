package fr.ugaritic.hellospring.springemp.repositories;

import fr.ugaritic.hellospring.springemp.models.Compagnie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CompagnieRepository extends JpaRepository<Compagnie, String> {

}