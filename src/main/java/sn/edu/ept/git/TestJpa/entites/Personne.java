package sn.edu.ept.git.TestJpa.entites;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@DiscriminatorColumn(name = "FONCTION")
@DiscriminatorValue("GUEST")
@Inheritance(strategy = InheritanceType.JOINED)
public class Personne {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String prenom;

    private String nom;

    @Enumerated(EnumType.STRING)
    private Genre genre;

    private Boolean isSn;

    @Embedded
    private Contact contact;


}