package mcp_server.observation;

import java.util.List;

public record EnterpriseReport(
        String company_name,
        int year,
        String currency_unit,
        String stock_unit,
        List<EseMonthlyDataDto> datas
) {
}
