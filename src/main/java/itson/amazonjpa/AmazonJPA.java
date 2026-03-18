package itson.amazonjpa;

import itson.amazonjpa.util.JPAUtil;
import jakarta.persistence.EntityManager;

/**
 *
 * @author Ricardo
 */
public class AmazonJPA {

    public static void main(String[] args) {
        try {
            EntityManager em = JPAUtil.getEntityManager();
            
            if (em.isOpen()) {
                System.out.println("Las tablas del sistema se han creado");
                em.close();
            }
            
            JPAUtil.close();
            
        } catch (Exception e) {
            System.err.println("Error durante la generación de tablas: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
