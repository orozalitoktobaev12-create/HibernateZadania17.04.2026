package org.example.repository;

import org.example.entity.Phone;

import java.util.List;

public interface PhoneRepository {
    void savePhone(Phone phone);
    Phone findById(Long id);
    List<Phone> findAll();
    void updatePhone(Long id, Phone phone);
    void deletePhone(Long id);
    List<Phone> findByBrand(String brand);
    List<Phone>findByPriceLessThan(double price);
    List<Phone> findByModelContains(String keyword);
}
