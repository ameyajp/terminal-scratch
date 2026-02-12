import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List; // You will likely need this for exception handling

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

   public String catFile() {
    List<String> tokens = Shelltokenizer.tokenize(input);
    
    String[] splitWords = tokens.toArray(new String[0]);

    try {
        // ProcessBuilder processBuilder = new ProcessBuilder(splitWords);
        // processBuilder.redirectErrorStream(true);

        // Process p = processBuilder.start();

        // BufferedReader br = new BufferedReader(
        //         new InputStreamReader(p.getInputStream()));
         StringBuilder result = new StringBuilder();
        for(int i=1;i<splitWords.length;i++){
            
        
        File file = new File(splitWords[i]);
        if (!file.exists()) {   
            System.out.println("cat: " + splitWords[i] + ": No such file or directory");
            return result.toString();
        }   
            BufferedReader br = new BufferedReader(new InputStreamReader(new java.io.FileInputStream(file)));

       

        String line;boolean first = true;

             while ((line = br.readLine()) != null) {
                 if (!first) {
                      result.append("\n");
                }
                  result.append(line);
                  first = false;
             }
             br.close();
        }

        return result.toString();

    } catch (IOException e) {
        System.out.println("cat: " + splitWords[1] + ": No such file or directory");
    }
    return "";
}

    
}