package mcp_server.tools;

import com.fasterxml.jackson.databind.ObjectMapper;
import mcp_server.model.fromJsonData.FinancialReport;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import java.io.IOException;

@Service
public class JsonReaderService {

    @Value("classpath:dataBaseInit.json")
    private Resource dbInit;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public FinancialReport getFinancialReport() {
        try {
            return objectMapper.readValue(dbInit.getInputStream(), FinancialReport.class);
        } catch (IOException e) {
            throw new RuntimeException("Erreur de lecture du rapport financier.", e);
        }
    }
}

