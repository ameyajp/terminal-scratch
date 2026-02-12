import java.util.*; 
import java.io.File;
import java.io.BufferedReader;
import java.io.IOException; // You will likely need this for exception handling
import java.io.InputStreamReader; 

public class Externalcommands {
    private String fullCommand;

    public Externalcommands(String input){
        this.fullCommand=input;
    }

    public String execute() throws Exception{
        String pathEnv = System.getenv("PATH");
        String[] paths = pathEnv.split(System.getProperty("path.separator"));
        List<String> tokens = Shelltokenizer.tokenize(fullCommand);
        String[] splitWords = tokens.toArray(new String[0]);
        for (String path : paths) {
            File file = new File(path, splitWords[0]);
            if (file.exists() && file.canExecute()) {
                
                ProcessBuilder processBuilder = new ProcessBuilder(splitWords);
                Process p = processBuilder.start();
                BufferedReader br = new BufferedReader(
               new InputStreamReader(p.getInputStream())
      );

           String line;
           List<String> lines=new ArrayList<>();
          while ((line = br.readLine()) != null) {
              lines.add(line);
           }
           String[] lineArray=lines.toArray(new String[0]);
           return String.join("\n",lineArray);
            }
        }
        System.out.println(splitWords[0] + ": not found");
        return "";
    }

}