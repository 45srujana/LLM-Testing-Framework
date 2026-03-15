package engine;

import client.ChatGPTClient;
import client.ClaudeClient;
import models.Prompt;
import models.PromptResult;
import utils.JsonReader;
import utils.ReportGenerator;
import validator.ResponseValidator;

import java.util.ArrayList;
import java.util.List;

public class PromptRunner {

    public static void run() {

        // Read prompts from JSON
        List<Prompt> prompts = JsonReader.readPrompts();

        // Store results for report
        List<PromptResult> results = new ArrayList<>();

        for (Prompt p : prompts) {

            // Call ChatGPT
            String chatgptResponse = ChatGPTClient.ask(p.prompt);

            // Call Claude
            String claudeResponse = ClaudeClient.ask(p.prompt);

            // Validate responses
            boolean chatgptResult =
                    ResponseValidator.validate(chatgptResponse, p.expected);

            boolean claudeResult =
                    ResponseValidator.validate(claudeResponse, p.expected);

            // Print results in console
            System.out.println("Prompt: " + p.prompt);

            System.out.println("ChatGPT Response: " + chatgptResponse);
            System.out.println("ChatGPT Result: " + chatgptResult);

            System.out.println("Claude Response: " + claudeResponse);
            System.out.println("Claude Result: " + claudeResult);

            System.out.println("------------------------------------");

            // Store results
            PromptResult result = new PromptResult();

            result.prompt = p.prompt;
            result.chatgptResponse = chatgptResponse;
            result.claudeResponse = claudeResponse;

            result.chatgptResult = chatgptResult;
            result.claudeResult = claudeResult;

            results.add(result);
        }

        // Generate HTML report
        ReportGenerator.generate(results);

        System.out.println("Report generated in /reports/result-report.html");
    }
}