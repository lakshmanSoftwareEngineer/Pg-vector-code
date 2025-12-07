package tech.kayalalakshman.springaichatclientbuilder;

import jakarta.annotation.PostConstruct;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.document.Document;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.embedding.EmbeddingRequest;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class OllamaController {
    private ChatClient chatClient;
    @Autowired
    private EmbeddingModel embeddingModel;
    @Autowired
    private VectorStore vectorStore;

    public OllamaController(ChatClient.Builder builder,ChatMemory chatMemory){
//        this.chatClient = ChatClient.create(client);
        this.chatClient = builder
                .defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory).build())
                .build();
    }
    @GetMapping("/{req}")
    public String home(@PathVariable String req){
         String response = chatClient
                 .prompt(req)
                 .call()
                 .content();
         response+="\n"+chatClient.prompt(req).call().chatResponse().getMetadata().toString();

        return response;
    }
    @PostMapping("/api/embeddings")
    public float[] embededing(@RequestParam String message){
        List<String> req = new ArrayList<>();
        req.add("hi");
        System.out.println(embeddingModel.call(new EmbeddingRequest(req,null)).getMetadata().getModel());
        return embeddingModel.embed(message);
    }

    @PostMapping("/api/products")
    public List<Document> getProducts(@RequestParam String text){

        return vectorStore.similaritySearch(text);
    }

}
