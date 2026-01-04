package mcp_server.repository;

import mcp_server.model.EseMonthlyData;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EseMonthlyDataRepository extends JpaRepository<EseMonthlyData,Integer> {
}
