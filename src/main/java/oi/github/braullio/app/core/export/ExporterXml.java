package oi.github.braullio.app.core.export;

import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component("xml")
class ExporterXml implements Exporter {

    @Override
    public String export(String[] data) {
        if (data == null || data.length == 0) {
            return "<root></root>";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("<root>");
        for (String item : sanitized(data)) {
            sb.append("<item>").append(item).append("</item>");
        }

        sb.append("</root>");
        return sb.toString();
    }

    private String[] sanitized(String[] data) {
        return Arrays.stream(data).map(s -> s == null ? "" : s).toArray(String[]::new);
    }
}
