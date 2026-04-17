package org.example;

import org.example.config.DatabaseConfig;
import org.example.entity.Phone;
import org.example.repository.PhoneRepository;
import org.example.service.PhoneService;
import org.example.service.serviceImpl.PhoneServiceImpl;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {

        PhoneService phoneService=new PhoneServiceImpl();
     //  phoneService.savePhone(new Phone("Vivo","vivo14",189.0));
        // System.out.println(phoneService.findById(1L));
        //System.out.println(phoneService.findAll());
       // phoneService.updatePhone(1L,new Phone("Sansung","samsungA",13000));
        // phoneService.deletePhone(6L);
       //System.out.println(phoneService.findByBrand("vivo14"));
       // System.out.println(phoneService.findByPriceLessThan(189));
        System.out.println(phoneService.findByModelContains("v"));


    }
}
