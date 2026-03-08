
package com.alura.forohub.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "topicos")
public class Topico {

 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long id;

 private String titulo;
 private String mensaje;
 private String curso;
 private LocalDateTime fechaCreacion = LocalDateTime.now();

 public Topico(){}

 public Topico(String titulo,String mensaje,String curso){
  this.titulo = titulo;
  this.mensaje = mensaje;
  this.curso = curso;
 }

 public Long getId(){return id;}
 public String getTitulo(){return titulo;}
 public String getMensaje(){return mensaje;}
 public String getCurso(){return curso;}
 public LocalDateTime getFechaCreacion(){return fechaCreacion;}

 public void setTitulo(String titulo){this.titulo=titulo;}
 public void setMensaje(String mensaje){this.mensaje=mensaje;}
 public void setCurso(String curso){this.curso=curso;}
}
