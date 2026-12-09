package com.spring.LearnSpringAI.services;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.document.Document;
import org.springframework.ai.embedding.DocumentEmbeddingModel;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class EmbeddingAndVectorService {

    private final EmbeddingModel embeddingModel;
   private final VectorStore vectorStore;

    public float[] ingestEmbeddedData(String text) {

        Document document =
                new Document(text);

        vectorStore.add(
                List.of(document));
        return embeddingModel.embed(document);
    }

    public void ingestEmbeddedDataList(String text){
        Document document =new Document(text);



        List<Document> movieDocuments = List.of(

                new Document(
                        """
                        Interstellar is a science fiction movie directed by Christopher Nolan.
                        The story follows a group of astronauts who travel through a wormhole
                        in search of a new habitable planet for humanity. The movie explores
                        themes such as time dilation, gravity, survival, and human relationships.
                        """,
                        Map.of(
                                "title", "Interstellar",
                                "year", 2014,
                                "genre", "Science Fiction",
                                "director", "Christopher Nolan",
                                "language", "English",
                                "runtimeMinutes", 169,
                                "imdbRating", 8.7
                        )
                ),

                new Document(
                        """
                        The Dark Knight is a superhero crime thriller directed by Christopher Nolan.
                        Batman faces the Joker, a criminal mastermind who seeks to create chaos
                        in Gotham City. The film is widely regarded as one of the greatest
                        superhero movies ever made.
                        """,
                        Map.of(
                                "title", "The Dark Knight",
                                "year", 2008,
                                "genre", "Action",
                                "subGenre", "Crime Thriller",
                                "director", "Christopher Nolan",
                                "language", "English",
                                "runtimeMinutes", 152,
                                "imdbRating", 9.0
                        )
                ),

                new Document(
                        """
                        Inception is a science fiction action film directed by Christopher Nolan.
                        The movie follows a team of specialists who enter people's dreams
                        to steal or implant ideas. It explores concepts such as dreams,
                        subconsciousness, memory, and reality.
                        """,
                        Map.of(
                                "title", "Inception",
                                "year", 2010,
                                "genre", "Science Fiction",
                                "subGenre", "Action Thriller",
                                "director", "Christopher Nolan",
                                "language", "English",
                                "runtimeMinutes", 148,
                                "imdbRating", 8.8
                        )
                )
        );
        //vectorStore.add(List.of(document));
        vectorStore.add(movieDocuments);


    }

    public float[] getEmbeddingText(String text){

        return embeddingModel.embed(text);
    }

    public List<Document> getSimilaritySearch(String query)
    {
       // return vectorStore.similaritySearch(query);
        return vectorStore.similaritySearch(SearchRequest.builder()
                .query(query)
                .topK(2)
                .build());
    }

}
