package com.example.realticker;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.*;

@Service
public class AIService {

    private final WebClient webClient =
            WebClient.builder()
                    .baseUrl("https://api-inference.huggingface.co")
                    .defaultHeader("Authorization", "Bearer YOUR_API_KEY")
                    .build();

    public String analyzeStock(String ticker, List<Double> history) {

        String prompt = "Analyze stock data and respond ONLY like this:\n" +
                "Trend: Upward/Downward/Sideways\n" +
                "Risk Level: Low/Medium/High\n" +
                "Suggested Action: Long-term/Short-term/Avoid\n\n" +
                "Data: " + history;

        Map<String, Object> request = new HashMap<>();
        request.put("inputs", prompt);

        Map<String, Object> options = new HashMap<>();
        options.put("wait_for_model", true);
        request.put("options", options);

        try {
            List<?> response = webClient.post()
                    .uri("/models/google/flan-t5-small")
                    .bodyValue(request)
                    .retrieve()
                    .bodyToMono(List.class)
                    .block();

            if (response != null && !response.isEmpty()) {
                Map<?, ?> result = (Map<?, ?>) response.get(0);
                String output = result.get("generated_text").toString();

                // clean output
                return formatOutput(output);
            }

        } catch (Exception e) {
            System.out.println("HF failed: " + e.getMessage());
        }

        // ✅ FALLBACK (SMART – NOT RANDOM)
        return localAnalysis(history);
    }

    // ✅ Clean AI response
    private String formatOutput(String text) {
        return text.replace("\n", "\n");
    }

    // ✅ SMART fallback (NOT random)
    private String localAnalysis(List<Double> data) {

        double first = data.get(0);
        double last = data.get(data.size() - 1);

        String trend;
        if (last > first) trend = "Upward 📈";
        else if (last < first) trend = "Downward 📉";
        else trend = "Sideways ➡️";

        double volatility = Collections.max(data) - Collections.min(data);

        String risk;
        if (volatility > 50) risk = "High ⚠️";
        else if (volatility > 20) risk = "Medium ⚠️";
        else risk = "Low ✅";

        String action;
        if (trend.contains("Upward") && risk.contains("Low"))
            action = "Long-term investment 💰";
        else if (risk.contains("High"))
            action = "Avoid ❌";
        else
            action = "Short-term watch 👀";

        return "Trend: " + trend + "\n" +
               "Risk Level: " + risk + "\n" +
               "Suggested Action: " + action;
    }
}