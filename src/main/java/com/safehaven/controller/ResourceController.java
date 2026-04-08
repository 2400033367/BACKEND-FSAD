package com.safehaven.controller;

import com.safehaven.model.Resource;
import com.safehaven.service.ResourceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/resources")
@CrossOrigin(origins = "http://localhost:3000") // Connects to your React app
public class ResourceController {

    @Autowired
    private ResourceService resourceService;

    // GET all resources: http://localhost:8081/api/resources
    @GetMapping
    public List<Resource> getAll() {
        return resourceService.getAllResources();
    }

    // POST a new resource: http://localhost:8081/api/resources/add
    @PostMapping("/add")
    public Resource add(@RequestBody Resource resource) {
        return resourceService.addResource(resource);
    }

    // DELETE a resource: http://localhost:8081/api/resources/{id}
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        resourceService.deleteResource(id);
        return "Resource deleted successfully";
    }
}