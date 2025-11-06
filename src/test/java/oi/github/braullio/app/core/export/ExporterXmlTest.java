package oi.github.braullio.app.core.export;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ExporterXmlTest {

    private final ExporterXml exporter = new ExporterXml();

    @Test
    void should_return_xml_successful() {
        String[] data = {"banana", "maçã", "laranja"};
        String result = exporter.export(data);
        assertThat(result).isNotNull().isEqualTo(expected());
    }

    @Test
    void should_return_header_root_when_param_is_empty() {
        String[] data = {};
        assertThat(exporter.export(data)).isEqualTo(expectedEmpty());
    }

    @Test
    void should_deal_when_nulls() {
        String[] data = {"banana", null, "laranja", null};
        String result = exporter.export(data);
        assertThat(result).isNotNull().isEqualTo(expectedWithNull());
    }

    private String expected() {
        return "<root><item>banana</item><item>maçã</item><item>laranja</item></root>";
    }

    private String expectedEmpty() {
        return "<root></root>";
    }

    private String expectedWithNull() {
        return "<root><item>banana</item><item></item><item>laranja</item><item></item></root>";
    }
}