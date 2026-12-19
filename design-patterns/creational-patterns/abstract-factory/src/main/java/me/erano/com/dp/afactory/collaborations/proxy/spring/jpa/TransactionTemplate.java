package me.erano.com.dp.afactory.collaborations.proxy.spring.jpa;

import me.erano.com.dp.afactory.collaborations.proxy.spring.jpa.factories.EntityManager;
import me.erano.com.dp.afactory.collaborations.proxy.spring.jpa.products.EntityTransaction;

// Spring'deki TransactionTemplate + JpaTransactionManager + TransactionSynchronizationManager'ın sadeleştirilmiş hali.
// @Transactional bir metot çağrıldığında olan budur: EntityManager açılır ve o anki thread'e bağlanır.
public class TransactionTemplate {

    private static final ThreadLocal<EntityManager> CURRENT = new ThreadLocal<>();

    private final EntityManagerFactory entityManagerFactory;

    public TransactionTemplate(EntityManagerFactory entityManagerFactory) {
        this.entityManagerFactory = entityManagerFactory;
    }

    // Transaction yoksa null döner.
    public static EntityManager currentEntityManager() {
        return CURRENT.get();
    }

    // Sadeleştirme: iç içe transaction desteklenmez.
    public void execute(Runnable action) {
        try (EntityManager entityManager = entityManagerFactory.createEntityManager()) {
            EntityTransaction transaction = entityManager.getTransaction();
            transaction.begin();
            CURRENT.set(entityManager);
            try {
                action.run();
            } catch (RuntimeException e) {
                transaction.rollback();
                throw e;
            } finally {
                CURRENT.remove();
            }
            transaction.commit();
        }
    }
}
