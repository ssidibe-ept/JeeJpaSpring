package sn.edu.ept.git.TestJpa.entites;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "region")
public class Region {
    @EmbeddedId
    private RegionId id;

    @Column(nullable = false)
    private String nom;

}