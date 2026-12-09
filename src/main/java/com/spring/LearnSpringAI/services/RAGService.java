package com.spring.LearnSpringAI.services;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.document.Document;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.reader.pdf.PagePdfDocumentReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.text.Normalizer;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RAGService {

    private final ChatClient chatClient;
    private final EmbeddingModel embeddingModel;
    private final VectorStore vectorStore;

    @Value("classpath:faqs.pdf")
    private Resource pdfResource;


//Extract Transform and Load (ETL)
    public void StorePDFDocChunkEmbeddingsOnce()
    {
//extract
        PagePdfDocumentReader pagePdfDocumentReader =new PagePdfDocumentReader(pdfResource);
        List<Document> pages=pagePdfDocumentReader.read();

//tranform
        List<Document> cleanedDocs = pages.stream()
                .map(doc -> new Document(
                        Normalizer.normalize(
                                doc.getText(),
                                Normalizer.Form.NFKC),
                        doc.getMetadata()))
                .toList();

        TokenTextSplitter tokenTextSplitter = TokenTextSplitter.builder().withChunkSize(100).build();
        List<Document> chunks = tokenTextSplitter.apply(cleanedDocs);
        chunks.forEach(document ->
                System.out.println(document.getText()));
//load
        vectorStore.add(chunks);


    }


    public String askAI(String text){

        //retrieve
        List<Document> documentList=vectorStore.similaritySearch(
                SearchRequest.builder().
                        query(text).
                        topK(2).
                        //filterExpression("category == 'space'").
                        build());
        if (documentList == null || documentList.isEmpty()) {
            return "I don't know";
        }
        System.out.println("Documents Found: " + documentList.size());
        String context=documentList.stream().map(a->a.getText()).collect(Collectors.joining("\n\n"));

        //augument
        String systemPrompt = """
                                Use only the following context to answer the user's question.
                                
                                Context:
                                {context}
                                
                                If the answer is not found in the context, say "I don't know".
                                
                                Do not use any information outside the provided context.
         
                                """;
        PromptTemplate promptTemplate =new PromptTemplate(systemPrompt);
        String systemPromptToBeUsed =promptTemplate.render(Map.of("context",context));

        //generate
         return chatClient.prompt().
                system(systemPromptToBeUsed).
                 user(text).
                 advisors( new SimpleLoggerAdvisor()).
                 call().
                 content();
    }



}
