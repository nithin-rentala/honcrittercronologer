package com.udacity.jdnd.course3.critter.service;

import com.udacity.jdnd.course3.critter.Repository.CustomerRepository;
import com.udacity.jdnd.course3.critter.Repository.PetRepository;
import com.udacity.jdnd.course3.critter.entities.Customer;
import com.udacity.jdnd.course3.critter.entities.Pet;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class PetService {
    @Autowired
    PetRepository petRepository;

    @Autowired
    CustomerRepository customerRepository;

    @PersistenceContext
    EntityManager entityManager;

    public Pet savePet(Pet pet) {
        Pet saved = petRepository.save(pet);
        // Flush and refresh so the Customer's pets collection is updated in-session
        entityManager.flush();
        if (saved.getCustomer() != null) {
            entityManager.refresh(saved.getCustomer());
        }
        return saved;
    }

    public List<Pet> getAllPets() {
        return petRepository.findAll();
    }

    public Pet getPetById(Long id) {
        return petRepository.getOne(id);
    }

    public List<Pet> getPetsByOwner(Long ownerId) {
        return petRepository.findByCustomerId(ownerId);
    }
}
