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
   final FruitsRepository fruitsRepository;

    public FruitsService(FruitsRepository fruitsRepository){
        this.fruitsRepository = fruitsRepository;
    }
    public List<Fruits> getAllFruits(){
        return fruitsRepository.findAll();
    }
    public Fruits createFruit(Fruits fruit){
        return fruitsRepository.save(fruit);
    }
    public Optional<Fruits> getFruitById(Long idFruit){
       return fruitsRepository.findById(idFruit);
    }
}
