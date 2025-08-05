package com.dimsoftstage.gestionfruit.services;

import com.dimsoftstage.gestionfruit.models.Fruits;
import com.dimsoftstage.gestionfruit.repositories.FruitsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FruitsService {

    @Autowired
   private final FruitsRepository fruitsRepository;

    public FruitsService(FruitsRepository fruitsRepository){
        this.fruitsRepository = fruitsRepository;
    }
    public List<Fruits> getAllFruits(){
        return fruitsRepository.findAll();
    }
    public Fruits createFruit(Fruits fruit){
        return fruitsRepository.save(fruit);
    }
    /*public Fruits rechercheFruitByID(Long id){
        return fruitsRepository.findAllById(id).orElseThrows(()->new RuntimeException("le produit demander n'existe pas"));
    }

     */

    public Fruits updatFruits(Long idFruit, Fruits fruits){
        return fruitsRepository.findById(idFruit)
                .map(f->{
                    f.setNomFruit(fruits.getNomFruit());
                    f.setCouleurFruit(fruits.getCouleurFruit());
                    f.setDescriptionFruit(fruits.getDescriptionFruit());
                    return fruitsRepository.save(f);
                }).orElseThrow(()->new RuntimeException("le produit demamander n'existe pas "));

        }
        public String deleteFruit(Long idFruits){
            fruitsRepository.deleteById(idFruits);
            return "votre produit a ete supprimer avec succes ";
    }
}
