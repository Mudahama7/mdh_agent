package mcp_server.observation;

public record EseMonthlyDataDto(
        int month,
        double revenue,
        double expenses,
        double profit,
        int customer_acquisition,
        int marketing_spend,
        boolean product_launched,
        double stock_price_change
) {
}
