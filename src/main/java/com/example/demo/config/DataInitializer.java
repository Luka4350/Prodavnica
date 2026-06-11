package com.example.demo.config;

import com.example.demo.model.*;
import com.example.demo.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private KorisnikRepository korisnikRepository;

    @Autowired
    private KategorijaRepository kategorijaRepository;

    @Autowired
    private IgrackaRepository igrackaRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Kreiraj ADMIN korisnika ako ne postoji
        if (!korisnikRepository.existsByUsername("admin")) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setEmail("admin@example.com");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRole("ADMIN");
            korisnikRepository.save(admin);
            System.out.println("Admin kreiran - username: admin, password: admin123");
        }

        // Kreiraj obicnog korisnika ako ne postoji
        if (!korisnikRepository.existsByUsername("user")) {
            User user = new User();
            user.setUsername("user");
            user.setEmail("user@example.com");
            user.setPassword(passwordEncoder.encode("user123"));
            user.setRole("USER");
            korisnikRepository.save(user);
            System.out.println("User kreiran - username: user, password: user123");
        }

        // Kreiraj kategorije
        if (kategorijaRepository.count() == 0) {
            Kategorija k1 = new Kategorija("Lego", "Lego kockice za decu");
            Kategorija k2 = new Kategorija("Akcione figure", "Superheroji i akcione figure");
            Kategorija k3 = new Kategorija("Društvene igre", "Monopol, Šah, itd.");
            kategorijaRepository.save(k1);
            kategorijaRepository.save(k2);
            kategorijaRepository.save(k3);
            System.out.println("Kategorije kreirane");
        }
    }
}