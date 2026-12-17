package com.xinda.management;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

import java.util.List;

@RestController
public class ManagementController {

    @Autowired
    RestClient inventoryRestClient;

    @GetMapping("/management/books")
    public List<BookDTO> getManagement() {
        return inventoryRestClient.get()
                .uri("api/books")
                .retrieve()
                .body(new ParameterizedTypeReference<List<BookDTO>>()  {
                });
    }
}
