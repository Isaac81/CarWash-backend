package com.isaac.mr_carwash.backend.address;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class AddressServiceImpl implements AddressService {
    final private AddressRepository repository;

    public AddressServiceImpl(AddressRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Address> findAll() {
        return (List<Address>) repository.findAll();
    }

    @Override
    public Optional<Address> findById(UUID id) {
        return repository.findById(id);
    }

    @Override
    public List<Address> findByStreetName(String street) {
        return repository.findByStreetName(street);
    }

    @Override
    public List<Address> findByZipCode(int zip) {
        return repository.findByZipCode(zip);
    }

    @Override
    public List<Address> findByNeighborhood(String neighborhood) {
        return repository.findByNeighborhood(neighborhood);
    }

    @Override
    public List<Address> findByStreetNameAndExternalNumberAndNeighborhood(String street, int number, String neighborhood) {
        return repository.findByStreetNameAndExternalNumberAndNeighborhood(street, number, neighborhood);
    }

    @Override
    public Address save(Address address) {
        return repository.save(address);
    }

    @Override
    public Optional<Address> deleteById(UUID id) {
        Optional<Address> addressOptional = repository.findById(id);
        repository.deleteById(id);
        return addressOptional;
    }
}
