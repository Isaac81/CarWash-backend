package com.isaac.mr_carwash.backend.subsidiary;

import com.isaac.mr_carwash.backend.address.Address;
import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import org.hibernate.validator.constraints.Length;

import java.util.UUID;

@Entity
@Table(name = "subsidiaries")
public class Subsidiary {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(nullable = false, unique = true)
    private String name;
    @Column(nullable = false)
    private String phoneNumber;
    @Length(max = 39)
    @Column(nullable = false)
    private String ipAddress;
    @ManyToOne
    @JoinColumn(name = "address_id")
    private Address address;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }
}
