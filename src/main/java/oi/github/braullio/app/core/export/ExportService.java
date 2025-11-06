package oi.github.braullio.app.core.export;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class ExportService {

    private final Map<String, Exporter> exporters;

    @Autowired
    ExportService(Map<String, Exporter> exporters) {
        this.exporters = exporters;
    }

    public String export(String type, String[] data) {
        if (type == null || type.isBlank()) {
            throw new ExporterNotFoundException("Tipo nulo ou vazio");
        }

        Exporter exporter = exporters.get(type.toLowerCase());
        if (exporter == null) {
            throw new ExporterNotFoundException(type);
        }

        return exporter.export(data);
    }
}