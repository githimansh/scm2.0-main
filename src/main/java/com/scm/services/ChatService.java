package com.scm.services;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

    public String getAIResponse(String userMessage) {
        try {
            Client client = new Client(); // Reads API key from GEMINI_API_KEY
            GenerateContentResponse response = client.models.generateContent(
                    "gemini-2.5-flash", // model name
                    userMessage,
                    null // optional params
            );
            return response.text();
        } catch (Exception e) {
            e.printStackTrace();
            return "⚠️ Sorry, I’m having trouble connecting to the Gemini AI service right now.";
        }
    }
}
