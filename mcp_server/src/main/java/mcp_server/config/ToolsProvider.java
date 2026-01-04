package mcp_server.config;

import lombok.AllArgsConstructor;
import mcp_server.tools.AgentsTools;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@AllArgsConstructor
@Configuration
public class ToolsProvider {

    private final AgentsTools agentsTools;

    @Bean
    public MethodToolCallbackProvider getMethodToolCallbackProvider() {
        return MethodToolCallbackProvider.builder()
                .toolObjects(agentsTools)
                .build();
    }


}
