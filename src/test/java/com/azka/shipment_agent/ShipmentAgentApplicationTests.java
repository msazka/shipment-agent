package com.azka.shipment_agent;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

@SpringBootTest(properties = {
		"spring.ai.mcp.client.enabled=false",
		"spring.ai.google.genai.api-key=test"
})
class ShipmentAgentApplicationTests {

	// Mocked so the startup runner doesn't call Gemini or need the MCP server
	@MockitoBean
	ShipmentAgent shipmentAgent;

	@Test
	void contextLoads() {
	}

}
