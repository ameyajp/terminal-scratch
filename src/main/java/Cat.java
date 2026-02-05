import java.util.*; 
import java.io.File;
import java.io.BufferedReader;
import java.io.IOException; // You will likely need this for exception handling
import java.io.InputStreamReader; 
import java.util.regex.*;

class Cat{
    String input;
    public Cat(String input){
        this.input=input;
    }
    
    public String processEscapes(String token) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < token.length(); i++) {
            char c = token.charAt(i);
            if (c == '\\' && i + 1 < token.length()) {
                char nextChar = token.charAt(i + 1);
                switch (nextChar) {
                    case 'n':
                        result.append('\n');
                        break;
                    case 't':
                        result.append('\t');
                        break;
                    case '\\':
                        result.append('\\');
                        break;
                    case '"':
                        result.append('"');
                        break;
                    case '\'':
                        result.append('\'');
                        break;
                    default:
                        result.append(nextChar); // If it's an unrecognized escape, just add the next character
                }
                i++; // Skip the next character since it's part of the escape sequence
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }
    
   public void catFile() {
    List<String> tokens = new ArrayList<>();

    Matcher m = Pattern.compile("([^\\s\"']+|\"[^\"]*\"|'[^']*')\\s*").matcher(input);

    while (m.find()) {
        String token = m.group(1).replaceAll("^['\"]|['\"]$", "");
        token=processEscapes(token);
        tokens.add(token);
    }

    String[] splitWords = tokens.toArray(new String[0]);

    try {
        ProcessBuilder processBuilder = new ProcessBuilder(splitWords);
        processBuilder.redirectErrorStream(true);

        Process p = processBuilder.start();

        BufferedReader br = new BufferedReader(
                new InputStreamReader(p.getInputStream()));

        StringBuilder result = new StringBuilder();

        String line;
        while ((line = br.readLine()) != null) {
            result.append(line).append("\n");
        }

        System.out.print(result);

    } catch (IOException e) {
        System.out.println("cat: " + splitWords[1] + ": No such file or directory");
    }
}

    
}