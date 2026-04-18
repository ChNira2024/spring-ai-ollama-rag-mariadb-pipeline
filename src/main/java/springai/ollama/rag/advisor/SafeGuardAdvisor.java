package springai.ollama.rag.advisor;

import java.util.List;

import org.springframework.ai.chat.client.ChatClientRequest;
import org.springframework.ai.chat.client.ChatClientResponse;
import org.springframework.ai.chat.client.advisor.api.CallAdvisor;
import org.springframework.ai.chat.client.advisor.api.CallAdvisorChain;
import org.springframework.stereotype.Component;

import springai.ollama.rag.exception.UnsafeInputException;

@Component
public class SafeGuardAdvisor implements CallAdvisor {

	private static final List<String> BLOCKED = List.of("delete", "hack", "drop");

	@Override
	public ChatClientResponse adviseCall(ChatClientRequest request, CallAdvisorChain chain) {

		String input = request.prompt().toString().toLowerCase();

		if (input.contains("del"
				+ "ete") || input.contains("hack")) {
			throw new UnsafeInputException ("You enter Unsafe input");
		}

		return chain.nextCall(request);
	}

	@Override
	public String getName() {
		return "safeguard-advisor";
	}

	@Override
	public int getOrder() {
		return 0; // runs before logging
	}
}