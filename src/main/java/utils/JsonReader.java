package utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import models.Prompt;

import java.io.InputStream;
import java.util.Arrays;
import java.util.List;


public class JsonReader {
    public static List<Prompt> readPrompts() {

        try {

            ObjectMapper mapper = new ObjectMapper();

            InputStream inputStream =
                    JsonReader.class
                            .getClassLoader()
                            .getResourceAsStream("prompts.json");

            if (inputStream == null) {
                throw new RuntimeException("prompts.json file not found in resources");
            }

            Prompt[] prompts =
                    mapper.readValue(inputStream, Prompt[].class);

            return Arrays.asList(prompts);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
