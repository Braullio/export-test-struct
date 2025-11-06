package oi.github.braullio.app;

import lombok.AllArgsConstructor;
import oi.github.braullio.app.core.export.ExportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class Runner implements CommandLineRunner {

    @Autowired
    private ExportService service;

    @Override
    public void run(String... args) {
        String[] data = {"João", "Maria", "José"};

        try {
            System.out.println(service.export("csv", data));
            System.out.println(service.export("xml", data));
            System.out.println(service.export("json", data));
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }
}
