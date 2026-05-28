package com.passly.passly.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


import com.passly.passly.model.Visita;
import com.passly.passly.service.LocalTuristicoServ;

@RestController
@RequestMapping("/localTuristico")

public class LocalTuristicoCont {

    @Autowired
    private LocalTuristicoServ service;

    @PostMapping
    public localTuristicoMod criar(
        @RequestBody localTuristicoMod localTuristicoMod) {

    return service.criar(localTuristicoMod);
    }

    @PutMapping("/{id}")
    public localTuristicoMod editar(
            @PathVariable long id,
            @RequestBody localTuristicoMod localTuristicoMod) {

        return service.editar(id, localTuristicoMod);
    }

    @DeleteMapping("/{id}")
    public void deletar(
        @PathVariable long id) {

        service.deletar(id);
    }

    @GetMapping("/{id}")
    public localTuristicoMod buscarPorId(
        @PathVariable long id) {

        return service.buscarPorId(id);
        }

    @GetMapping("/{id}/visitas")
    public List<Visita> listarVisistas(
        @PathVariable long id) {

        return service.listarVisistas(id);
}
}