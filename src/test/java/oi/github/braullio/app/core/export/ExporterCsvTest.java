package oi.github.braullio.app.core.export;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ExporterCsvTest {

    private final ExporterCsv exporter = new ExporterCsv();

    @Test
    void should_return_csv_successful() {
        String[] data = {"banana", "maçã", "laranja"};
        String result = exporter.export(data);
        assertThat(result).isNotNull().isEqualTo(expected()).doesNotContain(";", "\n").contains(",");
    }

    @Test
    void should_return_blank_string_when_param_is_empty() {
        String[] data = {};
        assertThat(exporter.export(data)).isNotNull().isEmpty();
    }

    @Test
    void should_deal_when_nulls() {
        String[] data = {"banana", null, "laranja", null};
        String result = exporter.export(data);
        assertThat(result).isNotNull().isEqualTo(expectedWithNull()).doesNotContain(";", "\n").contains(",");
    }

    private String expected() {
        return "banana,maçã,laranja";
    }

    private String expectedWithNull() {
        return "banana,,laranja,";
    }
}