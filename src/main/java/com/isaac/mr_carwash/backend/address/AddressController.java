package com.isaac.mr_carwash.backend.address;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1.0.0/address")
public class AddressController {
    final private AddressServiceImpl service;

    public AddressController(AddressServiceImpl service) {
        this.service = service;
    }

    @GetMapping()
    public ResponseEntity<List<Address>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Address> findById(@PathVariable UUID id) {
        Optional<Address> addressOptional = service.findById(id);
        if (addressOptional.isPresent()) {
            return ResponseEntity.ok(addressOptional.orElseThrow());
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/street/{street}")
    public ResponseEntity<List<Address>> findByStreetName(@PathVariable String street) {
        return ResponseEntity.ok(service.findByStreetName(street));
    }

    @GetMapping("/zip_code/{zip}")
    public ResponseEntity<List<Address>> findByZipCode(@PathVariable int zip) {
        return ResponseEntity.ok(service.findByZipCode(zip));
    }

    @GetMapping("/neighborhood/{neighborhood}")
    public ResponseEntity<List<Address>> findByNeighborhood(@PathVariable String neighborhood) {
        return ResponseEntity.ok(service.findByNeighborhood(neighborhood));
    }

    @GetMapping("/complete")
    public ResponseEntity<List<Address>> findByStreetNumberAndNeighborhood(@RequestParam String street,
                                                                           @RequestParam int number,
                                                                           @RequestParam String neighborhood) {
        return ResponseEntity.ok(service.findByStreetNameAndExternalNumberAndNeighborhood(street, number, neighborhood));
    }

    @PostMapping()
    public ResponseEntity<Address> create(@RequestBody Address address) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(address));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Address> update(@PathVariable UUID id, @RequestBody Address address) {
        Optional<Address> addressOptional = service.findById(id);
        if (addressOptional.isPresent()) {
            Address addressToUpdate = addressOptional.orElseThrow();
            addressToUpdate.setExternalNumber(address.getExternalNumber());
            addressToUpdate.setStreetName(address.getStreetName());
            addressToUpdate.setInternalNumber(address.getInternalNumber());
            addressToUpdate.setNeighborhood(address.getNeighborhood());
            addressToUpdate.setCity(address.getCity());
            addressToUpdate.setState(address.getState());
            addressToUpdate.setZipCode(address.getZipCode());
            addressToUpdate.setCountry(address.getCountry());

            return ResponseEntity.status(HttpStatus.CREATED).body(service.save(addressToUpdate));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Address> deleteById(@PathVariable UUID id) {
        Optional<Address> addressOptional = service.findById(id);
        if (addressOptional.isPresent()) {
            Address addressDeleted = service.deleteById(id).orElseThrow();
            return ResponseEntity.status(HttpStatus.OK).body(addressDeleted);
        }
        return ResponseEntity.notFound().build();
    }
}
