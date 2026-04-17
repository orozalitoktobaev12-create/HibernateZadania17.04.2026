package org.example.repository.repositoryImpl;

import jakarta.persistence.EntityManager;
import org.example.config.DatabaseConfig;
import org.example.entity.Phone;
import org.example.repository.PhoneRepository;
import org.hibernate.Session;

import java.util.List;

public class PhoneRepositoryImpl implements PhoneRepository {
    private final EntityManager entityManager = DatabaseConfig.getEntityManager();

    @Override
    public void savePhone(Phone phone) {
        entityManager.getTransaction().begin();
        entityManager.persist(phone);
        entityManager.getTransaction().commit();
        entityManager.close();

    }

    @Override
    public Phone findById(Long id) {
        entityManager.getTransaction().begin();
        Phone phone = entityManager.find(Phone.class, id);
        entityManager.getTransaction().commit();
        entityManager.close();

        return phone;
    }

    @Override
    public List<Phone> findAll() {
        entityManager.getTransaction().begin();
        List<Phone> resultList = entityManager.createQuery("select a from Phone as a", Phone.class).getResultList();
        entityManager.getTransaction().commit();
        entityManager.close();
        return  resultList;
    }

    @Override
    public void updatePhone(Long id, Phone phone) {
        entityManager.getTransaction().begin();
        Phone phone1 = entityManager.find(Phone.class, id);
        phone1.setBrand(phone.getBrand());
        phone1.setModel(phone.getModel());
        phone1.setPrice(phone.getPrice());
        entityManager.merge(phone1);
        entityManager.getTransaction().commit();
        entityManager.close();
    }

    @Override
    public void deletePhone(Long id) {
        entityManager.getTransaction().begin();
        Phone phone=entityManager.find(Phone.class,id);
        entityManager.remove(phone);
        entityManager.getTransaction().commit();
        entityManager.close();


    }

    @Override
    public List<Phone> findByBrand(String brand) {
        entityManager.getTransaction().begin();
        List<Phone> phones=entityManager.createQuery("select p from Phone p where p.brand = :brand",Phone.class)
                .setParameter("brand",brand) .getResultList();
                entityManager.getTransaction().commit();
                entityManager.close();

        return phones;


    }

    @Override
    public List<Phone> findByPriceLessThan(double price) {
        entityManager.getTransaction().begin();
        List<Phone> phones=entityManager.createQuery("select a from Phone a where a.price=:price",Phone.class)
        .setParameter("price",price).getResultList();
        entityManager.getTransaction().commit();
        entityManager.close();

        return phones;
    }

    @Override
    public List<Phone> findByModelContains(String keyword) {
        entityManager.getTransaction().begin();
        List<Phone> phones=entityManager.createQuery("select s from  Phone s where s.model like:keyword",Phone.class)
                .setParameter("keyword","%"+keyword+"%")
                .getResultList();
                entityManager.getTransaction().commit();
                entityManager.close();
        return  phones;
    }
}
