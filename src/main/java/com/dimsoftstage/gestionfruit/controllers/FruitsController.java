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
   private final FruitsService fruitsService;
    public FruitsController(FruitsService fruitsService){
        this.fruitsService = fruitsService;
    }
    @GetMapping("/getAllFruits")
    public ResponseEntity<List<Fruits>> getAllFruits(){
        return new ResponseEntity<>(fruitsService.getAllFruits(), HttpStatus.OK);
    }
    @PostMapping("/createFruits")
    public ResponseEntity<Fruits> createFruits(@RequestBody Fruits fruits){
        return  new ResponseEntity<>(fruitsService.createFruit(fruits), HttpStatus.CREATED);
    }
    /*@GetMapping("/{idFruits}")
    public ResponseEntity<Fruits> getFruitByIds(@PathVariable Long idFruits){
        Fruits fruits=  fruitsService.getFruitById(idFruits);
        if(fruits.isPresent()){
            return new ResponseEntity<>(fruits.get(), HttpStatus.OK);
        }
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

     */
    @PutMapping("/updateFruit/{idFruits}")
    public Fruits updateFruit(@PathVariable Long idFruits, @RequestBody Fruits fruits){
        return fruitsService.updatFruits(idFruits, fruits);

    }
    @DeleteMapping("/deleteFruits/{id}")
    public String deleteFruits(@PathVariable Long id){
        return fruitsService.deleteFruit(id);
    }



}
