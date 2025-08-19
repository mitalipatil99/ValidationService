package com.transactions.demo.service;

import com.transactions.demo.model.Report;
import com.transactions.demo.model.ReportItem;
import com.transactions.demo.parser.CSVParser;
import com.transactions.demo.parser.JSONParser;
import com.transactions.demo.parser.TransactionParser;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.stereotype.Component;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

@Component
public class ValidationRunner implements CommandLineRunner {
    private final ValidationService service;
    private final String outputPath;

    public ValidationRunner(ValidationService service,  @Value("${outputpath}") String outputPath) {
        this.service = service;
        this.outputPath=outputPath;
    }
    @Override
    public void run(String... args) throws Exception {

        Path outputFolder = Path.of(outputPath);
        if (!Files.exists(outputFolder)) {
            Files.createDirectory(outputFolder);
        }
        // load all files under /resources/input/
        PathMatchingResourcePatternResolver resolver = new PathMatchingResourcePatternResolver();
        Resource[] resources = resolver.getResources("classpath:input/*");

        for (Resource res : resources) {
            System.out.println("Validating file: " + res.getFilename());

            // run validation service per file
            TransactionParser parser = determineParser(res.getFilename());
            try (InputStream stream = res.getInputStream()) {
                Report report = service.validate(stream, parser);

                String reportFileName = res.getFilename() + "-report.txt";
                Path outputPath = outputFolder.resolve(reportFileName);

                //write failed records to the output path.
                try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputPath.toFile()))) {
                    if (report.getFailedRecords().isEmpty()) {
                        writer.write("No invalid records found.");
                    } else {
                        for (ReportItem item : report.getFailedRecords()) {
                            writer.write("ReferenceNumber : " + item.getReference()
                                    + " | Description : " + item.getDescription());
                            writer.newLine();
                        }
                    }
                }

                System.out.println("Report written to: " + outputPath.toAbsolutePath());
            }
            catch(Exception e){
                System.out.println(e.getMessage());
            }
        }
    }

    private TransactionParser determineParser(String filename) {
        if (filename.toLowerCase().endsWith(".csv")) {
            return new CSVParser();
        }
        return new JSONParser();
    }

}
