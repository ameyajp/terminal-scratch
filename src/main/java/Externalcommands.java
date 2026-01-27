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

    public void execute() throws Exception{
        String pathEnv = System.getenv("PATH");
        String[] paths = pathEnv.split(System.getProperty("path.separator"));

        for (String path : paths) {
            File file = new File(path, fullCommand.split(" ")[0]);
            if (file.exists() && file.canExecute()) {
                String[] splitWords=fullCommand.split(" ");
                ProcessBuilder processBuilder = new ProcessBuilder(splitWords);
                Process p = processBuilder.start();
                BufferedReader br = new BufferedReader(
               new InputStreamReader(p.getInputStream())
      );

           String line;
          while ((line = br.readLine()) != null) {
              System.out.println(line);
           }
           return;
            }
        }
        System.out.println(fullCommand.split(" ")[0] + ": not found");
    }

}