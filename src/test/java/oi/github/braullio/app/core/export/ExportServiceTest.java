package oi.github.braullio.app.core.export;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InOrder;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

class ExportServiceTest {

    private static final String[] DATA = {"banana", "maçã", "laranja"};

    private Exporter csvExporter;
    private Exporter xmlExporter;
    private ExportService service;

    @BeforeEach
    void setUp() {
        csvExporter = mock(Exporter.class);
        xmlExporter = mock(Exporter.class);
        Map<String, Exporter> exporters = Map.of("csv", csvExporter, "xml", xmlExporter);
        service = new ExportService(exporters);
    }

    @Test
    void should_exporter_not_found_exception_when_type_is_null() {
        assertThatThrownBy( () -> service.export(null, DATA)).isInstanceOf(ExporterNotFoundException.class)
                .hasMessage(expectedErrorWithTypeNullOrBlank());
    }

    @Test
    void should_exporter_not_found_exception_when_type_is_empty() {
        assertThatThrownBy( () -> service.export("", DATA)).isInstanceOf(ExporterNotFoundException.class)
                .hasMessage(expectedErrorWithTypeNullOrBlank());
    }

    @Test
    void should_exporter_not_found_exception_when_type_not_valid() {
        String type = "json";
        String[] data = {"banana", "maçã", "laranja"};

        assertThatThrownBy( () -> service.export(type, data)).isInstanceOf(ExporterNotFoundException.class)
                .hasMessage(expectedErrorWithType(type));
    }

    @Test
    void should_return_xml_when_type_is_xml() {
        when(csvExporter.export(DATA)).thenReturn(expectedXml());

        assertThat(service.export("csv", DATA)).isEqualTo(expectedXml());
        InOrder inOrder = inOrder(csvExporter, xmlExporter);
        inOrder.verify(csvExporter, times(1)).export(DATA);
        verifyNoInteractions(xmlExporter);
    }

    @Test
    void should_return_csv_when_type_is_csv() {
        when(xmlExporter.export(DATA)).thenReturn(expectedCsv());
        assertThat(service.export("xml", DATA)).isEqualTo(expectedCsv());

        InOrder inOrder = inOrder(csvExporter, xmlExporter);
        inOrder.verify(xmlExporter, times(1)).export(DATA);
        verifyNoInteractions(csvExporter);
    }

    private String expectedCsv() {
        return "banana,maçã,laranja";
    }

    private String expectedXml() {
        return "<root><item>banana</item><item>maçã</item><item>laranja</item></root>";
    }

    private static String expectedErrorWithType(String type) {
        return "Tipo de exportação desconhecido: " + type;
    }

    private static String expectedErrorWithTypeNullOrBlank() {
        return "Tipo de exportação desconhecido: Tipo nulo ou vazio";
    }
}