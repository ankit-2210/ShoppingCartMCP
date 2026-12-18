
package com.mcp.config;

import com.mcp.tools.ShoppingCartTools;

import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class McpToolConfig {

    @Bean
    public ToolCallbackProvider shoppingCartToolCallbackProvider(
            ShoppingCartTools shoppingCartTools) {

        return MethodToolCallbackProvider.builder()
                .toolObjects(shoppingCartTools)
                .build();
    }
}
