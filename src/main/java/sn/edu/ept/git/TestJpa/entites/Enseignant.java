package sn.edu.ept.git.TestJpa.entites;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@DiscriminatorValue("FORMATEUR")
public class Enseignant extends Personne {

    @Column(nullable = false)
    private String matiere;
}
