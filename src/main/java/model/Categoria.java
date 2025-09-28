/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 *
 * @author SUITE
 */

@Entity
@Table(name="tb_categorias")
public class Categoria {
    
    @Id
    @Column(name = "idCategoria")
    private int id;
    
    @Column(name = "descripcion", length = 45)
    private String descripcion;
    
    public void setId(){
        this.id = id;
    }
    
    public int getId(){
        return id;
    }
    
    public void setDecripcion(String descripcion){
        this.descripcion = descripcion;
    }
    
    public String getDescripcion(){
        return descripcion;
    }
}
