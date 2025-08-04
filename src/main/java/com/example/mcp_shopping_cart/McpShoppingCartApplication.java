package com.example.mcp_shopping_cart;

import org.springframework.ai.support.ToolCallbacks;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class McpShoppingCartApplication {

	public static void main(String[] args) {
		SpringApplication.run(McpShoppingCartApplication.class, args);
	}


	@Bean
	public  List<ToolCallback> tools(ShoppingCartService shoppingCartService){
		return List.of(ToolCallbacks.from(shoppingCartService));
	}

}
