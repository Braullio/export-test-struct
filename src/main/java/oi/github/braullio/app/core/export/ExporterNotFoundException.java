package oi.github.braullio.app.core.export;

public class ExporterNotFoundException extends RuntimeException {
    public ExporterNotFoundException(String type) {
        super("Tipo de exportação desconhecido: " + type);
    }
}
