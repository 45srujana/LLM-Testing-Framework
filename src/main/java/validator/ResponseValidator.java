package validator;

public class ResponseValidator {
    public static boolean validate(String response, String expected) {

        return response
                .toLowerCase()
                .contains(expected.toLowerCase());

    }
}
