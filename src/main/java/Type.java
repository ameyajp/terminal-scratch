import java.util.*; 
import java.io.File;

class Type{
    private String input;
    private static Set<String> builtInCommands=new HashSet<>(Arrays.asList("echo","type","exit","pwd"));


    public Type(String input){
        this.input=input;
    }

    public String exec()
    {
        String[] splitWords=input.split(" ");
         if(builtInCommands.contains(splitWords[1]))
            {
                return splitWords[1]+" is a shell builtin";
            }
            else{
                return type(splitWords[1]);
            }
    }

    
  public static String type(String command) {
        String pathEnv = System.getenv("PATH");
        String[] paths = pathEnv.split(System.getProperty("path.separator"));

        for (String path : paths) {
            File file = new File(path, command);
            if (file.exists() && file.canExecute()) {
                return command + " is " + file.getAbsolutePath();
                
            }
        }
        System.out.println(command + ": not found");
        return "";
    }


}