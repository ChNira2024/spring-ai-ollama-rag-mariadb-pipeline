package springai.ollama.rag.advisor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClientRequest;
import org.springframework.ai.chat.client.ChatClientResponse;
import org.springframework.ai.chat.client.advisor.api.CallAdvisor;
import org.springframework.ai.chat.client.advisor.api.CallAdvisorChain;
import org.springframework.ai.chat.client.advisor.api.StreamAdvisor;
import org.springframework.ai.chat.client.advisor.api.StreamAdvisorChain;

import reactor.core.publisher.Flux;

public class TokenPrintAdvisor implements CallAdvisor, StreamAdvisor {

	private Logger logger = LoggerFactory.getLogger(TokenPrintAdvisor.class);

	@Override
	public ChatClientResponse adviseCall(ChatClientRequest chatClientRequest, CallAdvisorChain callAdvisorChain) {
		
		this. logger. info("My Token Print Advisor is called:");
		
		this.logger.info("Request: "+ chatClientRequest.prompt().getContents());
		
		ChatClientResponse chatClientResponse = callAdvisorChain.nextCall(chatClientRequest);
		
		this. logger.info("Number of Request Token: " + chatClientResponse.chatResponse().getMetadata().getUsage().getPromptTokens());


		this.logger.info("Token advisor: Response received from the model:");

		this.logger.info("Response: " + chatClientResponse.chatResponse().getResult().getOutput().getText());
		this. logger.info("Number of Response Token: " + chatClientResponse.chatResponse().getMetadata().getUsage().getCompletionTokens());
		
		this. logger.info("Total Token consumed(Request + Response): " + chatClientResponse.chatResponse().getMetadata().getUsage().getTotalTokens());
	return chatClientResponse;
	
	}
	
	//This is use for Streaming api(advisor/stream-chat)
	@Override
	public Flux<ChatClientResponse> adviseStream(ChatClientRequest chatClientRequest,StreamAdvisorChain streamAdvisorChain) {
		Flux<ChatClientResponse> chatClientResponseFlux = streamAdvisorChain.nextStream(chatClientRequest);
		return chatClientResponseFlux;
	}

	@Override
	public String getName() {
		// TODO Auto-generated method stub
		return "token-advisor";
	}

	@Override
	public int getOrder() {
		return 0; //lower get higher/first priority
	}

}
