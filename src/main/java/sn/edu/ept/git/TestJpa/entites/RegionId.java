package sn.edu.ept.git.TestJpa.entites;

import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
@Embeddable
public class RegionId {
    private String code;

    private String  codePays;
}
