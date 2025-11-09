import org.hibernate.SessionFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.orm.hibernate5.HibernateTransactionManager;
import util.HibernateConfig;

public class TestHibernate {

    public static void main(String[] args) {
        System.out.println("=== Test de la configuration Hibernate ===\n");
        
        ApplicationContext context = new AnnotationConfigApplicationContext(HibernateConfig.class);

        System.out.println("1. Vérification de la SessionFactory...");
        SessionFactory sessionFactory = context.getBean(SessionFactory.class);
        if (sessionFactory != null) {
            System.out.println("   ✓ SessionFactory configurée correctement.");
            System.out.println("     Classe: " + sessionFactory.getClass().getName());
        } else {
            System.out.println("   ✗ SessionFactory non trouvée.");
        }

        System.out.println("\n2. Vérification du Transaction Manager...");
        HibernateTransactionManager txManager = context.getBean(HibernateTransactionManager.class);
        if (txManager != null) {
            System.out.println("   ✓ Transaction Manager configuré correctement.");
            System.out.println("     Classe: " + txManager.getClass().getName());
        } else {
            System.out.println("   ✗ Transaction Manager non trouvé.");
        }
        
        System.out.println("\n=== Configuration validée avec succès ===");
    }
}

