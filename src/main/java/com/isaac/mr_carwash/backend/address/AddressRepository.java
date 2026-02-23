package com.isaac.mr_carwash.backend.address;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface AddressRepository extends CrudRepository<Address, UUID> {
    List<Address> findByStreetName(String street);
    List<Address> findByZipCode(int zip);
    List<Address> findByNeighborhood(String neighborhood);
    @Query("SELECT a FROM Address a WHERE a.streetName LIKE %?1% AND a.externalNumber = ?2 AND a.neighborhood = ?3")
    List<Address> findByStreetNameAndExternalNumberAndNeighborhood(String street, int number, String neighborhood);

}
