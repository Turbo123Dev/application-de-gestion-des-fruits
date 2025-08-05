package com.dimsoftstage.gestionfruit.repositories;

import com.dimsoftstage.gestionfruit.models.Fruits;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FruitsRepository extends JpaRepository<Fruits, Long> {
}
