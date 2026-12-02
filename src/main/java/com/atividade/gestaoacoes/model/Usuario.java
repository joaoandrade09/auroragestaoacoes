package com.atividade.gestaoacoes.model;
import jakarta.persistence.*;
@Entity @Table(name = "usuario")
public class Usuario {
 @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,unique=true,length=100) private String username;
 @Column(nullable=false,length=100) private String senha;
 @Enumerated(EnumType.STRING) @Column(nullable=false,length=20) private Papel papel;
 @Column(nullable=false) private Boolean ativo;
 public Usuario(){} public Usuario(Long id,String username,String senha,Papel papel,Boolean ativo){this.id=id;this.username=username;this.senha=senha;this.papel=papel;this.ativo=ativo;}
 public Long getId(){return id;} public String getUsername(){return username;} public void setUsername(String v){username=v;} public String getSenha(){return senha;} public void setSenha(String v){senha=v;} public Papel getPapel(){return papel;} public void setPapel(Papel v){papel=v;} public Boolean getAtivo(){return ativo;} public void setAtivo(Boolean v){ativo=v;}
}
