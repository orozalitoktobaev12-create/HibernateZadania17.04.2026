package org.example.service.serviceImpl;

import org.example.entity.Phone;
import org.example.repository.PhoneRepository;
import org.example.repository.repositoryImpl.PhoneRepositoryImpl;
import org.example.service.PhoneService;

import java.util.List;

public class PhoneServiceImpl implements PhoneService {
    PhoneRepository phoneRepository=new PhoneRepositoryImpl();

    @Override
    public void savePhone(Phone phone) {
        phoneRepository.savePhone(phone);

    }

    @Override
    public Phone findById(Long id) {
        return  phoneRepository.findById(id);
    }

    @Override
    public List<Phone> findAll() {
        return  phoneRepository.findAll();
    }

    @Override
    public void updatePhone(Long id, Phone phone) {
        phoneRepository.updatePhone(id, phone);

    }

    @Override
    public void deletePhone(Long id) {
        phoneRepository.deletePhone(id);

    }

    @Override
    public List<Phone> findByBrand(String brand) {

        return   phoneRepository.findByBrand(brand);
    }

    @Override
    public List<Phone> findByPriceLessThan(double price) {
        return   phoneRepository.findByPriceLessThan(price);
    }

    @Override
    public List<Phone> findByModelContains(String keyword) {

        return   phoneRepository.findByModelContains(keyword);
    }
}
