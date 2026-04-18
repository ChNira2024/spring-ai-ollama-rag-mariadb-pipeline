package springai.ollama.rag.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.rag.advisor.RetrievalAugmentationAdvisor;
import org.springframework.ai.rag.generation.augmentation.ContextualQueryAugmenter;
import org.springframework.ai.rag.preretrieval.query.expansion.MultiQueryExpander;
import org.springframework.ai.rag.preretrieval.query.transformation.RewriteQueryTransformer;
import org.springframework.ai.rag.preretrieval.query.transformation.TranslationQueryTransformer;
import org.springframework.ai.rag.retrieval.join.ConcatenationDocumentJoiner;
import org.springframework.ai.rag.retrieval.search.VectorStoreDocumentRetriever;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

@Service
public class RagServiceImpl implements IRagService{
	private static final Logger logger = LoggerFactory.getLogger(RagServiceImpl.class);

    private final ChatClient chatClient;
    
    private VectorStore vectorStore;

    public RagServiceImpl(ChatClient chatClient,VectorStore vectorStore) {
        this.chatClient = chatClient;
        this.vectorStore = vectorStore;
    }

  //Use @Value to inject file
   // @Value("classpath:prompts/system-message.st")
    //private Resource systemMessageResource;
    
    @Value("classpath:prompts/user-message.st")
    private Resource userMessage;
    
    @Override
    public String askQuestion(String question) {
    	    var advisor = RetrievalAugmentationAdvisor.builder()

    	            // 🔹 Phase 1: Pre-retrieval
    	            .queryTransformers(
    	                    RewriteQueryTransformer.builder()
    	                            .chatClientBuilder(chatClient.mutate())
    	                            .build(),

    	                    TranslationQueryTransformer.builder()
    	                            .chatClientBuilder(chatClient.mutate())
    	                            .targetLanguage("english")
    	                            .build()
    	            )

    	            .queryExpander(
    	                    MultiQueryExpander.builder()
    	                            .chatClientBuilder(chatClient.mutate())
    	                            .numberOfQueries(3)
    	                            .build()
    	            )

    	            // 🔹 Phase 2: Retrieval
    	            .documentRetriever(
    	                    VectorStoreDocumentRetriever.builder()
    	                            .vectorStore(vectorStore)
    	                            .topK(3)
    	                            .similarityThreshold(0.3)
    	                            .build()
    	            )

    	            // 🔹 Phase 3: Join documents
    	            .documentJoiner(new ConcatenationDocumentJoiner())

    	            // 🔹 Phase 4: Augmentation
    	            .queryAugmenter(
    	                    ContextualQueryAugmenter.builder().build()
    	            )

    	            .build();

    	    // 🔥 Final LLM Call
    	    return chatClient.prompt()
    	            .advisors(advisor)
    	            .user(user -> user.text("Query: {query}")
    	                    .param("query", question))
    	            .call()
    	            .content();
    	}
}