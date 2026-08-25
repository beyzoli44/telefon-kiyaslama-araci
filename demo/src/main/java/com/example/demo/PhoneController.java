package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@RestController
public class PhoneController {

    @GetMapping("/api/filter")
    public List<Phone> getBestPhones(@RequestParam double budget, @RequestParam int camera, @RequestParam String brand) {
        List<Phone> phoneList = new ArrayList<>();

        // --- Klasik ve Fiyat/Performans Modelleri ---
        phoneList.add(new Phone("Apple", "iPhone 13", 88, 128, 4, 38000.0));
        phoneList.add(new Phone("Apple", "iPhone 14", 89, 128, 6, 45000.0)); // Düz 14 Eklendi!
        phoneList.add(new Phone("Samsung", "Galaxy S23 FE", 89, 256, 8, 25000.0));
        phoneList.add(new Phone("Xiaomi", "13T Pro", 90, 512, 12, 35000.0));
        phoneList.add(new Phone("Poco", "F5 Pro", 85, 256, 12, 28000.0));

        // --- Üst Segment Modeller ---
        phoneList.add(new Phone("Apple", "iPhone 15", 92, 128, 6, 52000.0)); // Düz 15 Eklendi!
        phoneList.add(new Phone("Apple", "iPhone 14 Pro", 95, 256, 6, 65000.0));
        phoneList.add(new Phone("Apple", "iPhone 15 Pro", 98, 256, 8, 75000.0));
        phoneList.add(new Phone("Samsung", "Galaxy S24 Ultra", 97, 512, 12, 70000.0));
        phoneList.add(new Phone("Huawei", "P60 Pro", 96, 256, 8, 55000.0));
        phoneList.add(new Phone("Xiaomi", "14 Ultra", 95, 512, 16, 60000.0));

        // --- Ultra Premium ve Katlanabilir Modeller ---
        phoneList.add(new Phone("Apple", "iPhone 15 Pro Max (1TB)", 99, 1024, 8, 110000.0));
        phoneList.add(new Phone("Samsung", "Galaxy Z Fold 5", 92, 512, 12, 85000.0));
        phoneList.add(new Phone("Huawei", "Mate X3", 94, 512, 12, 115000.0));
        phoneList.add(new Phone("Xiaomi", "Mix Fold 3", 93, 512, 12, 75000.0));

        List<Phone> suitablePhones = new ArrayList<>();

        for (Phone phone : phoneList) {
            // Marka filtresi kontrolü
            boolean isBrandMatch = brand.equals("Hepsi") || phone.getBrand().equalsIgnoreCase(brand);

            // Hem marka, hem kamera, hem de bütçe uyuyorsa listeye al
            if (isBrandMatch && phone.getCameraScore() >= camera && phone.getPrice() <= budget) {
                suitablePhones.add(phone);
            }
        }

        // Ucuzdan pahalıya sırala
        suitablePhones.sort(Comparator.comparingDouble(Phone::getPrice));
        return suitablePhones;
    }
}