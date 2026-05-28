package com.passly.passly.service;

import java.util.List;
import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.passly.passly.model.localTuristicoMod;
import com.passly.passly.model.Visita;
import com.passly.passly.repository.LocalTuristicoRep;

@Service
public class LocalTuristicoServ {
    
    @Autowired
    private LocalTuristicoRep repository;

     public LocalTuristicoMod criar(LocalTuristicoMod localTuristicoMod) {

        return repository.save(LocalTuristicoMod);
     }

     public localTuristicoMod editar(long id,
                                     localTuristicoMod novoLocal) {

        localTuristicoMod local = 
                repository.findById(id).orElse(null);

        if (local == null) {
            return null;
         }
        local.setNome(novoLocal.getNome());
        local.setCidade(novoLocal.getCidade());
        local.setDescricao(novoLocal.getDescricao());

        return repository.save(local);
        
}
public void deletar(long id) {
    repository.deleteById(id);
}

public localTuristicoMod buscarPorId(long id) {
    return repository.findById(id).orElse(null);
}

public List<Visita> listarVisistas(Long id) {

    return new ArrayList<>();
}
}