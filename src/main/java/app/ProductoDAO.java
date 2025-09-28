/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import model.Producto;

/**
 *
 * @author SUITE
 */
public class ProductoDAO {
    private EntityManagerFactory factory = Persistence.createEntityManagerFactory("mysqlconexion");
    
    public void registrar(Producto p){
        EntityManager em = factory.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(p);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }
    
    public List<Producto>Listar(){
        EntityManager em = factory.createEntityManager();
        return em.createQuery("SELECT p FROM Producto p", Producto.class).getResultList();
    }
}
