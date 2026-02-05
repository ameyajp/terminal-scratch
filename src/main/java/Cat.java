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

   public void catFile() {
    List<String> tokens = new ArrayList<>();

    Matcher m = Pattern.compile("([^\\s\"']+|\"[^\"]*\"|'[^']*')\\s*").matcher(input);

    while (m.find()) {
        tokens.add(m.group(1).replaceAll("^['\"]|['\"]$", ""));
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