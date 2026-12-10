package sn.edu.ept.git.TestJpa.entites;

import jakarta.persistence.*;
import jakarta.transaction.Transactional;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.Random;
import java.util.Scanner;

@Profile({"dev", "test"})
@Component
public class GenEtudiants implements CommandLineRunner {

    private static final double tauxFille=0.45;
    private static final double tauxEtrangers=0.04;

    @PersistenceContext
    private EntityManager em;


    private static Etudiant generateEtudiant(int num) {
        Genre genre;
        boolean isSN=true;
        String prenom;
        String nom;
        String [] prenomsData;
        if(Math.random()<tauxFille){
            genre=Genre.FEMININ;
            if(Math.random()< tauxEtrangers){
                System.out.println("gen etrangere");
                isSN=false;
                prenom=randomValue(DataUtils.PRENOMS_FILLE_AFR);
                nom=randomValue(DataUtils.NOMS_AFR);
            }else{
                System.out.println("gen senegalaise");
                prenom=randomValue(DataUtils.PRENOMS_FILLE_SN);
                nom=randomValue(DataUtils.NOMS_SN);
            }
        }else{
            genre=Genre.MASCULIN;
            System.out.println("gen garcon");
            if(Math.random()< tauxEtrangers){
                System.out.println("gen etranger");
                prenom=randomValue(DataUtils.GARCONS_AFR);
                nom=randomValue(DataUtils.NOMS_AFR);
                isSN=false;
            }else{
                System.out.println("gen senegalais");
                prenom=randomValue(DataUtils.PRENOMS_GARCON_SN);
                nom=randomValue(DataUtils.NOMS_SN);
            }
        }
        Etudiant e=new Etudiant();
        e.setPrenom(prenom);
        e.setGenre(genre);
        e.setNom(nom);
        e.setNiveau(1 + new Random().nextInt(5));
        e.setIsSn(isSN);
        String email=(prenom+"."+nom+num+"@ept.edu.sn").toLowerCase();
        email=email.replaceAll("\\s", "");
        email=email.replaceAll("[éèê]", "e");
        Contact c=new Contact();
        c.setEmail(email);
        e.setContact(c);
        return e;
    }

    public static String randomValue(String[] tab){
        Random rand= new Random();
        int pos=rand.nextInt(tab.length);
        return tab[pos];
        //return tab[new Random().nextInt(tab.length)];
    }

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        System.out.println("Init etudiant");
        for (int i = 1; i <= 100; i++) {
            Etudiant e=generateEtudiant(i);
            em.persist(e);
        }
    }
}
