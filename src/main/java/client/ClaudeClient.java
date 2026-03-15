package client;

public class ClaudeClient {
    public static String ask(String prompt){

        if(prompt.contains("2+2"))
            return "The answer is 4";

        if(prompt.contains("Capital of India"))
            return "New Delhi is the capital city of India";

        return "Unknown response";
    }
}
