package com.apex.eqp.inventory.repositories;

import com.apex.eqp.inventory.entities.RecalledProduct;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Set;


@Repository
public interface RecalledProductRepository extends JpaRepository<RecalledProduct, Integer> {

    @Query("SELECT r.name FROM RecalledProduct r")
    Set<String> getRecalledProductNames();
}
