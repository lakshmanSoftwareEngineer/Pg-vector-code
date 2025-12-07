package tech.kayalalakshman.springaichatclientbuilder;


import jakarta.annotation.PostConstruct;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.TextReader;
import org.springframework.ai.transformer.splitter.TextSplitter;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.List;

@Component
public class DataIntializer {
    @Autowired
    private VectorStore vectorStore;
    @PostConstruct
    public void initData() throws FileNotFoundException {
        TextReader reader = new TextReader(new ClassPathResource("Products.txt"));
        TokenTextSplitter splitter = new TokenTextSplitter();
        List<Document> documents = splitter.split(reader.get());
        vectorStore.add(documents);
    }
}
