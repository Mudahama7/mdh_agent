package mcp_server.model.fromJsonData;
import lombok.Data;

import java.util.List;

@Data
public class FinancialReport {
    private String company_name;
    private int year;
    private String currency_unit;
    private String stock_unit;
    private List<MonthlyData> data;
}
