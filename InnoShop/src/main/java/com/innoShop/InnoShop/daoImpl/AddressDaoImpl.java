package com.innoShop.InnoShop.daoImpl;

import com.innoShop.InnoShop.dao.AddressDao;
import com.innoShop.InnoShop.entity.Address;
import com.innoShop.InnoShop.repository.AddressRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class AddressDaoImpl implements AddressDao {

    @Autowired
    private AddressRepository addressRepository;

    @Override
    public Address save(Address address) {
        return addressRepository.save(address);
    }
}
