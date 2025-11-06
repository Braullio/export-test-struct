package oi.github.braullio.app.core.export;

import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component("csv")
class ExporterCsv implements Exporter {

    @Override
    public String export(String[] data) {
        return String.join(",", sanitized(data));
    }

    private String[] sanitized(String[] data) {
        return Arrays.stream(data).map(s -> s == null ? "" : s).toArray(String[]::new);
    }
}
