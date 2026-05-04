package com.example.de_004;

import com.example.de_004.model.entity.ComponentCategory;
import com.example.de_004.model.entity.KeyboardPart;
import com.example.de_004.repository.ComponentCategoryRepository;
import com.example.de_004.repository.KeyboardPartRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;

@SpringBootApplication
public class De004Application {

    public static void main(String[] args) {
        SpringApplication.run(De004Application.class, args);
    }
    @Bean
    CommandLineRunner init(ComponentCategoryRepository cateRepo,
                           KeyboardPartRepository partRepo) {
        return args -> {
            if (cateRepo.count() == 0) {

                ComponentCategory c1 = cateRepo.save(new ComponentCategory(null,"Switch","Switch type",null));
                ComponentCategory c2 = cateRepo.save(new ComponentCategory(null,"Keycap","Keycap set",null));
                ComponentCategory c3 = cateRepo.save(new ComponentCategory(null,"Keyboard Case","Keyboard case",null));

                for (int i = 1; i <= 12; i++) {
                    KeyboardPart p = new KeyboardPart();
                    p.setPartName("Part " + i);
                    p.setManufacturer("Brand " + i);
                    p.setPrice(100000.0 + i);
                    p.setReleaseDate(LocalDate.now().minusDays(i));
                    p.setCategory(i % 3 == 0 ? c1 : (i % 3 == 1 ? c2 : c3));
                    p.setInStock(true);
                    partRepo.save(p);
                }
            }
        };
    }
}
