package com.example.task1.item;

import edu.pzks.security25.config.SecurityConfig;
import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ItemService {

    private final ItemRepository repository;
    private final SecurityConfig securityConfig;

    private List<Item> items;

    @PostConstruct
    void init() {
        items.add(new Item("1", "name1", "description"));
        items.add(new Item("2", "name2", "description2"));
        items.add(new Item("3", "name3", "description3"));
        repository.saveAll(items);
    }

    public List<Item> getAll() {
        return repository.findAll();
    }

    public Item getById(String id) {
        return repository.findById(id).orElse(null);
    }

    public void deleteById(String id) {
        repository.deleteById(id);
    }

    public Item create(Item item) {

        return repository.save(item);
    }

    public Item update(Item item) {
        return repository.save(item);
    }
}