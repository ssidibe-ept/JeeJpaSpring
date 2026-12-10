package sn.edu.ept.git.TestJpa.entites;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.NamedQuery;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@NamedQuery(name = "Etudiant.search", query = "select e from Etudiant e where e.prenom like :txt or e.nom like :txt")
@DiscriminatorValue("ELEVE INGENIEUR")
public class Etudiant extends Personne{
    private Integer niveau;
    private String filiere;
    private String departement;

}