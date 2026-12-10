package sn.edu.ept.git.TestJpa.repositories;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sn.edu.ept.git.TestJpa.entites.Etudiant;

import java.util.List;
import java.util.Map;

@Repository
public class EtudiantRepository  {
    @PersistenceContext
    private EntityManager em;

    public List<Etudiant> search(Map<String,Object> filters, String order){
        String req="select e from Etudiant e ";
        String where="";
        if(filters!=null && !filters.isEmpty()){

        }
        return null;
    }
}
