package mcp_server.config;

import lombok.AllArgsConstructor;
import mcp_server.model.Enterprise;
import mcp_server.model.EseMonthlyData;
import mcp_server.model.fromJsonData.FinancialReport;
import mcp_server.repository.EnterpriseRepository;
import mcp_server.repository.EseMonthlyDataRepository;
import mcp_server.tools.CustomizedMapper;
import mcp_server.tools.JsonReaderService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@AllArgsConstructor
@Configuration
public class DataBaseInitializer {

    private final JsonReaderService reader;
    private final CustomizedMapper customizedMapper;

    @Bean
    CommandLineRunner initDatabase(
            EnterpriseRepository enterpriseRepository,
            EseMonthlyDataRepository eseMonthlyDataRepository
    ) {
        return args -> {
            if (enterpriseRepository.count() == 0 &&
                    eseMonthlyDataRepository.count() == 0)
            {
                FinancialReport report = reader.getFinancialReport();

                Enterprise ese = customizedMapper.mapFromReportToEnterprise(report);
                Enterprise savedEse = enterpriseRepository.save(ese);

                List<EseMonthlyData> datas = report.getData().stream().map(customizedMapper::mapFromReportToMonthlyData).toList();
                for (EseMonthlyData data : datas) {
                    data.setEnterprise(savedEse);
                }
                eseMonthlyDataRepository.saveAll(datas);
            }
        };
    }


}
