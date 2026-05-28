package com.passly.passly.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.passly.passly.model.localTuristicoMod;

public interface LocalTuristicoRep 
extends JpaRepository<localTuristicoMod, Long> {
    
}
