package com.freelance.service;

import com.openhtmltopdf.pdfboxout.PdfRendererBuilder;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import java.io.ByteArrayOutputStream;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class PdfService {

    private final TemplateEngine templateEngine;

    public byte[] render(String templateName, Map<String, Object> data) {
        try {
            Context context = new Context();
            context.setVariables(data);

            // 🧠 Render Thymeleaf template to HTML string
            String htmlContent = templateEngine.process(templateName, context);

            log.info("Rendering PDF for template: {}", templateName);

            ByteArrayOutputStream out = new ByteArrayOutputStream();

            // 🧩 Pass the rendered HTML string, not the template file
            PdfRendererBuilder builder = new PdfRendererBuilder();
            builder.useFastMode();
            // Register fonts
            builder.useFont(() -> getClass().getResourceAsStream("/fonts/Roboto-Regular.ttf"), "Roboto");
            builder.useFont(() -> getClass().getResourceAsStream("/fonts/Roboto-Bold.ttf"), "Roboto Bold");
            builder.useFont(() -> getClass().getResourceAsStream("/fonts/Roboto-Italic.ttf"), "Roboto Italic");
            builder.useFont(() -> getClass().getResourceAsStream("/fonts/Roboto-Light.ttf"), "Roboto Light");
            builder.useFont(() -> getClass().getResourceAsStream("/fonts/Roboto-Medium.ttf"), "Roboto Medium");

            // Add base URI to resolve relative resources
            builder.withHtmlContent(htmlContent.trim(), "file:///" + System.getProperty("user.dir"));

            // Configure PDF/UA compliance
            // builder.usePdfUaAccessibility(true);
            builder.useDefaultPageSize(8.27f, 11.69f, PdfRendererBuilder.PageSizeUnits.INCHES);

            builder.toStream(out);
            builder.run();

            return out.toByteArray();

        } catch (Exception e) {
            throw new RuntimeException("PDF render failed: " + e.getMessage(), e);
        }
    }
}
