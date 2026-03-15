package client;

public class ChatGPTClient {
    public static String ask(String prompt){

        if(prompt.contains("2+2"))
            return "2+2 equals 4";

        if(prompt.contains("Capital of India"))
            return "New Delhi is the capital of India";

        return "Unknown response";
    }
}
