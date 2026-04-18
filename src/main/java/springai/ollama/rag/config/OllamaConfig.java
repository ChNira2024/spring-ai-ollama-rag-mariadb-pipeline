package springai.ollama.rag.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.ollama.api.OllamaChatOptions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import springai.ollama.rag.advisor.SafeGuardAdvisor;
import springai.ollama.rag.advisor.TokenPrintAdvisor;

@Configuration 
public class OllamaConfig {

	private Logger logger = LoggerFactory.getLogger(OllamaConfig.class);
	
		@Bean
		public ChatClient chatClient(ChatClient.Builder builder) {
		    return builder
		    		.defaultAdvisors(new SimpleLoggerAdvisor(),new TokenPrintAdvisor(),new SafeGuardAdvisor())
		            .defaultOptions(
		                    OllamaChatOptions.builder()
		                            .model("llama3.2:3b")
		                            .temperature(0.3)
		                            .build()
		            )
		            .build();
		}
}