/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import lombok.Data;

/**
 *
 * @author SUITE
 */

@Entity
@Table(name = "tb_proveedor")
@Data
public class Proveedor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idproveedor;
    
    @Column(name = "nombre_rs", nullable=false, length =45)
    private String nombre_rs;
    
    @Column(name = "telefono", length =10)
    private String telefono;
    
    @Column(name = "email", length =45)
    private String email;
}
