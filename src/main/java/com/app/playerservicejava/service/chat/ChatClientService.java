package com.app.playerservicejava.service.chat;

import com.app.playerservicejava.model.Player;
import io.github.ollama4j.OllamaAPI;
import io.github.ollama4j.exceptions.OllamaBaseException;
import io.github.ollama4j.models.Model;
import io.github.ollama4j.models.OllamaResult;
import io.github.ollama4j.models.generate.OllamaGenerateRequestBuilder;
import io.github.ollama4j.types.OllamaModelType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import io.github.ollama4j.utils.OptionsBuilder;
import io.github.ollama4j.utils.PromptBuilder;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.List;

@Service
public class ChatClientService {
    private static final Logger LOGGER = LoggerFactory.getLogger(ChatClientService.class);

    @Autowired
    private OllamaAPI ollamaAPI;

    public List<Model> listModels() throws OllamaBaseException, IOException, URISyntaxException, InterruptedException {
        List<Model> models = ollamaAPI.listModels();
        return models;
    }

    public String chat() throws OllamaBaseException, IOException, InterruptedException {
        String model = "llama3.2";

        // https://ollama4j.github.io/ollama4j/intro
        PromptBuilder promptBuilder =
                new PromptBuilder()
                        .addLine("Recite a haiku about recursion.");

        boolean raw = false;
        OllamaResult response = ollamaAPI.generate(model, promptBuilder.build(), raw, new OptionsBuilder().build());
        return response.getResponse();
    }

    private String buildNicknamePrompt(Player player) {
        return String.format("""
        You are a baseball historian and nickname expert.
        
        Generate ONE creative nickname for this player. 
        Reply with ONLY the nickname, nothing else.
        
        Player profile:
        - Name: %s %s
        - Bats: %s | Throws: %s
        - Height: %s inches | Weight: %s lbs
        - Active: %s to %s
        
        Nickname:
        """,
            player.getFirstName(), player.getLastName(),
            player.getBats(), player.getThrowStats(),
            player.getHeight(), player.getWeight(),
            player.getDebut(), player.getFinalGame()
        );
    }
    public String nickname(Player player) throws OllamaBaseException, IOException, InterruptedException {
        String model = "llama3.2";
        String prompt = buildNicknamePrompt(player);
        // https://ollama4j.github.io/ollama4j/intro
        PromptBuilder promptBuilder =
            new PromptBuilder()
                .addLine(prompt);

        boolean raw = false;

        OllamaResult response = ollamaAPI.generate(model, promptBuilder.build(), raw, new OptionsBuilder().build());
        return response.getResponse();
    }

}
