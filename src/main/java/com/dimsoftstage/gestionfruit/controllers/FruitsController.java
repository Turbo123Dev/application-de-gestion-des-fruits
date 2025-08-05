package com.dimsoftstage.gestionfruit.controllers;


import com.dimsoftstage.gestionfruit.models.Fruits;
import com.dimsoftstage.gestionfruit.services.FruitsService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/fruits")
public class FruitsController {
    final FruitsService fruitsService;
    public FruitsController(FruitsService fruitsService){
        this.fruitsService = fruitsService;
    }
    @GetMapping
    public ResponseEntity<List<Fruits>> getAllFruits(){
        return new ResponseEntity<>(fruitsService.getAllFruits(), HttpStatus.OK);
    }
    @PostMapping
    public ResponseEntity<Fruits> createFruits(@RequestBody Fruits fruits){
        return  new ResponseEntity<>(fruitsService.createFruit(fruits), HttpStatus.CREATED);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Fruits> getFruitById(@PathVariable Long idFruits){
        Optional<Fruits> fruit = fruitsService.getFruitById(idFruits);
        if(fruit.isPresent()){
            return new ResponseEntity<>(fruit.get(), HttpStatus.OK);
        }
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }



}
