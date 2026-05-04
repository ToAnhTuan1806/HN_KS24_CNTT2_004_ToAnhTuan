package com.example.de_004.service;

import com.example.de_004.model.entity.KeyboardPart;
import org.springframework.data.domain.Page;

public interface KeyboardPartService {
    Page<KeyboardPart> getAll(int page);
    void save(KeyboardPart p);
    KeyboardPart getById(Long id);
    void delete(Long id);
}
