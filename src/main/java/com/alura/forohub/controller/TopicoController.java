
package com.alura.forohub.controller;

import com.alura.forohub.model.Topico;
import com.alura.forohub.repository.TopicoRepository;
import com.alura.forohub.dto.DatosRegistroTopico;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

 @Autowired
 private TopicoRepository repository;

 @GetMapping
 public List<Topico> listar(){
  return repository.findAll();
 }

 @PostMapping
 public ResponseEntity crear(@RequestBody DatosRegistroTopico datos){

  Topico topico = new Topico(
   datos.titulo(),
   datos.mensaje(),
   datos.curso()
  );

  repository.save(topico);

  return ResponseEntity.status(HttpStatus.CREATED).body(topico);
 }

 @DeleteMapping("/{id}")
 public ResponseEntity eliminar(@PathVariable Long id){

  repository.deleteById(id);

  return ResponseEntity.noContent().build();
 }

}
