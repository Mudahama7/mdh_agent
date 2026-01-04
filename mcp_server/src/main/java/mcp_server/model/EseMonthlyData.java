package mcp_server.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
@Entity
public class EseMonthlyData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private int month;
    private double revenue;
    private double expenses;
    private double profit;
    private int customer_acquisition;
    private int marketing_spend;
    private boolean product_launched;
    private double stock_price_change;

    @ManyToOne
    private Enterprise enterprise;

}