package mcp_server.tools;

import lombok.AllArgsConstructor;
import mcp_server.model.Enterprise;
import mcp_server.observation.EnterpriseReport;
import mcp_server.repository.EnterpriseRepository;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.util.Optional;

@AllArgsConstructor
@Service
public class AgentsTools {

    private final EnterpriseRepository enterpriseRepository;
    private final CustomizedMapper mapper;

    @Tool
    public EnterpriseReport getEnterpriseReport() {
        Optional<Enterprise> ese = enterpriseRepository.findById(1);
        return ese.map(enterprise -> new EnterpriseReport(
                enterprise.getCompany_name(),
                enterprise.getYear(),
                enterprise.getCurrency_unit(),
                enterprise.getStock_unit(),
                enterprise.getDatas().stream().map(mapper::mapFromMonthlyDataEntityToDto).toList()
        )).orElse(null);
    }

}
