package mcp_server.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor
@Data
@Entity
public class Enterprise {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String company_name;

    private int year;

    private String currency_unit;

    private String stock_unit;

    @OneToMany(mappedBy = "enterprise")
    private List<EseMonthlyData> datas;

}