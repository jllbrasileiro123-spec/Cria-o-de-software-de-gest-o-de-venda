/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestao_venda.maodelo.dominio;

import java.time.LocalDateTime;

/**
 *
 * @author jllbr
 */
public class usuario {
    
    private long id;
    private String nome;
    private String senha;
    private String usuario;
    private Perfil perfil;
    private boolean estado;
    private LocalDateTime DataHoraCriacao;
    private LocalDateTime ultimologin;

    public usuario() {
        this.estado = true;
    }

    public usuario(long id, String nome, String senha, String usuario, Perfil perfil, LocalDateTime DataHoraCriacao, LocalDateTime ultimologin) {
        this.id = id;
        this.nome = nome;
        this.senha = senha;
        this.usuario = usuario;
        this.perfil = perfil;
        this.DataHoraCriacao = DataHoraCriacao;
        this.ultimologin = ultimologin;
        this.estado = true;
    }

   

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public Perfil getPerfil() {
        return perfil;
    }

    public void setPerfil(Perfil perfil) {
        this.perfil = perfil;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    public LocalDateTime getDataHoraCriacao() {
        return DataHoraCriacao;
    }

    public void setDataHoraCriacao(LocalDateTime DataHoraCriacao) {
        this.DataHoraCriacao = DataHoraCriacao;
    }

    public LocalDateTime getUltimologin() {
        return ultimologin;
    }

    public void setUltimologin(LocalDateTime ultimologin) {
        this.ultimologin = ultimologin;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 29 * hash + (int) (this.id ^ (this.id >>> 32));
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final usuario other = (usuario) obj;
        return this.id == other.id;
    }
            
    public void reset(){
            this.estado = true;
            
    }
    public void mudarEstado(){
        this.estado = !this.estado;
    }
}
