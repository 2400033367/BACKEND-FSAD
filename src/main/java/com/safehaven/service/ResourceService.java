package com.safehaven.service;

import com.safehaven.model.Resource;
import com.safehaven.repository.ResourceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ResourceService {

    @Autowired
    private ResourceRepository resourceRepository;

    // CREATE: Save a new resource
    public Resource addResource(Resource resource) {
        return resourceRepository.save(resource);
    }

    // READ ALL: Get all available resources
    public List<Resource> getAllResources() {
        return resourceRepository.findAll();
    }

    // READ BY ID: Find a specific resource
    public Resource getResourceById(Long id) {
        return resourceRepository.findById(id).orElse(null);
    }

    // DELETE: Remove a resource
    public void deleteResource(Long id) {
        resourceRepository.deleteById(id);
    }
}