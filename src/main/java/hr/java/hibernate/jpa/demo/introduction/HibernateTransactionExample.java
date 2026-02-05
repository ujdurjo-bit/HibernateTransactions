package hr.java.hibernate.jpa.demo.introduction;

import hr.java.hibernate.jpa.demo.introduction.model.Food;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class HibernateTransactionExample {

    public static void main(String[] args) {
        // Kreiranje SessionFactory
        SessionFactory sessionFactory = new Configuration().configure().buildSessionFactory();

        // Otvaranje sesije
        Session session = sessionFactory.openSession();
        Transaction transaction = null;

        try {
            // Pokretanje transakcije
            transaction = session.beginTransaction();

            // Kreiranje i spremanje novog entiteta
            Food food = new Food();
            food.setName("Example Name");
//            session.save(food);
            session.persist(food);

            // Commitanje transakcije
            transaction.commit();
            System.out.println("Entity saved successfully!");
        } catch (Exception e) {
            // Rollbackanje transakcije u slučaju greške
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            // Zatvaranje sesije
            session.close();
            sessionFactory.close();
        }
    }
}
