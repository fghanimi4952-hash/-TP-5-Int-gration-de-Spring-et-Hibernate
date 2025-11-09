import dao.IDao;
import entities.Product;
import metier.ProductDaoImpl;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import util.HibernateConfig;

public class Presentation2 {

    public static void main(String[] args) {
        System.out.println("=== Démarrage de l'application Spring + Hibernate ===\n");
        System.out.println("Initialisation du contexte Spring...");
        
        try {
            ApplicationContext context = new AnnotationConfigApplicationContext(HibernateConfig.class);
            System.out.println("✓ Contexte Spring initialisé avec succès!\n");

        // Afficher tous les noms de beans pour debug
        System.out.println("=== Beans Spring détectés ===");
        for (String beanName : context.getBeanDefinitionNames()) {
            System.out.println("  - " + beanName + " : " + context.getType(beanName));
        }
        System.out.println();

        System.out.println("=== Récupération du DAO ProductDaoImpl ===");
        // Récupérer le bean par son nom car Spring crée un proxy JDK à cause de @Transactional
        IDao<Product> productDao = (IDao<Product>) context.getBean("productDao");
        System.out.println("DAO récupéré avec succès: " + productDao.getClass().getName());
        System.out.println();

        System.out.println("=== Création d'un nouveau produit ===");
        Product product = new Product();
        product.setName("Produit 1");
        product.setPrice(100.0);
        System.out.println("Produit créé: " + product);

        System.out.println("\n=== Sauvegarde du produit en base de données ===");
        productDao.create(product);
        System.out.println("✓ Produit sauvegardé avec succès!");
        System.out.println("  - ID: " + product.getId());
        System.out.println("  - Nom: " + product.getName());
        System.out.println("  - Prix: " + product.getPrice());
        
        } catch (Exception e) {
            System.err.println("\n✗ ERREUR lors de l'exécution:");
            System.err.println("  " + e.getMessage());
            e.printStackTrace();
            System.err.println("\nVérifiez que:");
            System.err.println("  1. MySQL est démarré");
            System.err.println("  2. La base de données 'base' existe");
            System.err.println("  3. Les identifiants dans application.properties sont corrects");
        }
    }
}

