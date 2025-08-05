package com.dimsoftstage.gestionfruit.models;


import jakarta.persistence.*;

@Entity
@Table(name = "fruit")
public class Fruits {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idFruit;

    private String nomFruit;

    private String couleurFruit;

    private String descriptionFruit;

    // getters et setters now

    public Long getIdFruit(){
        return idFruit;
    }
    public void setIdFruit(Long idFruit){
        this.idFruit = idFruit;
    }
    public String getNomFruit(){
        return nomFruit;
    }
    public void setNomFruit(String nomFruit){
        this.nomFruit = nomFruit;
    }
    public String getCouleurFruit(){
        return couleurFruit;
    }
    public void setCouleurFruit(String couleurFruit){
        this.couleurFruit = couleurFruit;
    }
    public String getDescriptionFruit(){
        return descriptionFruit;
    }
    public void setDescriptionFruit(String descriptionFruit){
        this.descriptionFruit=descriptionFruit;
    }

}
