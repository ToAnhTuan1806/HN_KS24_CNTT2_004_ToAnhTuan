package com.example.de_004.service.impl;

import com.example.de_004.model.entity.KeyboardPart;
import com.example.de_004.repository.KeyboardPartRepository;
import com.example.de_004.service.KeyboardPartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
public class KeyboardPartServiceImpl implements KeyboardPartService {
    @Autowired
    private KeyboardPartRepository repo;

    @Override
    public Page<KeyboardPart> getAll(int page) {
        return repo.findAll(PageRequest.of(page, 5));
    }

    @Override
    public void save(KeyboardPart p) {
        repo.save(p);
    }

    @Override
    public KeyboardPart getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
