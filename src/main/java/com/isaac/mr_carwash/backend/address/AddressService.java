package com.isaac.mr_carwash.backend.address;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface AddressService {
    List<Address> findAll();
    Optional<Address> findById(UUID id);
    List<Address> findByStreetName(String street);
    List<Address> findByZipCode(int zip);
    List<Address> findByNeighborhood(String neighborhood);
    List<Address> findByStreetNameAndExternalNumberAndNeighborhood(String street, int number, String neighborhood);
    Address save(Address address);
    Optional<Address> deleteById(UUID id);
}
