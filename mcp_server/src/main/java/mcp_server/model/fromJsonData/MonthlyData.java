package mcp_server.model.fromJsonData;

import lombok.Data;

@Data
public class MonthlyData {
    private int month;
    private double revenue;
    private double expenses;
    private double profit;
    private int customer_acquisition;
    private int marketing_spend;
    private boolean product_launched;
    private double stock_price_change;
}