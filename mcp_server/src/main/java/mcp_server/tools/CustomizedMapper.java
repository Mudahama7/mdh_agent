package mcp_server.tools;

import mcp_server.model.Enterprise;
import mcp_server.model.EseMonthlyData;
import mcp_server.model.fromJsonData.FinancialReport;
import mcp_server.model.fromJsonData.MonthlyData;
import mcp_server.observation.EseMonthlyDataDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomizedMapper {

    public Enterprise mapFromReportToEnterprise(FinancialReport report) {
        Enterprise ese = new Enterprise();

        ese.setCompany_name(report.getCompany_name());
        ese.setYear(report.getYear());
        ese.setCurrency_unit(report.getCurrency_unit());
        ese.setStock_unit(report.getStock_unit());

        return ese;
    }

    public EseMonthlyData mapFromReportToMonthlyData(MonthlyData data){
        EseMonthlyData monthlyData = new EseMonthlyData();

        monthlyData.setMonth(data.getMonth());
        monthlyData.setExpenses(data.getExpenses());
        monthlyData.setRevenue(data.getRevenue());
        monthlyData.setProfit(data.getProfit());
        monthlyData.setCustomer_acquisition(data.getCustomer_acquisition());
        monthlyData.setMarketing_spend(data.getMarketing_spend());
        monthlyData.setProduct_launched(data.isProduct_launched());
        monthlyData.setStock_price_change(data.getStock_price_change());

        return monthlyData;
    }

    public EseMonthlyDataDto mapFromMonthlyDataEntityToDto(EseMonthlyData data){
        return new EseMonthlyDataDto(
                data.getMonth(),
                data.getRevenue(),
                data.getExpenses(),
                data.getProfit(),
                data.getCustomer_acquisition(),
                data.getMarketing_spend(),
                data.isProduct_launched(),
                data.getStock_price_change()
        );
    }

}
