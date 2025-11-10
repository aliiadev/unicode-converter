import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class TextToUnicode {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8));
        StringBuilder input = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            input.append(line);
        }

        StringBuilder result = new StringBuilder();
        for (char c : input.toString().toCharArray()) {
            result.append(String.format("\\u%04x", (int) c));
        }

        System.out.print(result.toString());
    }
}
