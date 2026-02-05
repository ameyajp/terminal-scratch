import java.util.*; 
import java.io.File;

public class Main {

    private static Set<String> builtInCommands=new HashSet<>(Arrays.asList("echo","type","exit","pwd"));

    
    public static void main(String[] args) throws Exception {
        // TODO: Uncomment the code below to pass the first stage
        while(true){
        System.out.print("$ ");
        Scanner scanner=new Scanner(System.in);
        String input=scanner.nextLine();
        if(input.equals("exit")){break;}
        
        String[] splitWords=input.split(" ");
        if(splitWords[0].equals("echo")){
            String echoOutput=input.substring(5);
            Integer i=0;
            String result="";
            while(i<echoOutput.length()){
                if(echoOutput.charAt(i)=='\''||echoOutput.charAt(i)=='"')
                {
                    i++;
                    if(echoOutput.charAt(i-1)=='"'){
                        while((i<echoOutput.length() && echoOutput.charAt(i)!='"')){
                            result+=echoOutput.charAt(i);
                            i++;
                        }
                    }
                    else if(echoOutput.charAt(i-1)=='\''){
                    while((i<echoOutput.length() && echoOutput.charAt(i)!='\'')){
                        result+=echoOutput.charAt(i);
                        i++;
                    }}

                }
                else{
                    if(echoOutput.charAt(i)==' '){
                        if(result.length()>0&& result.charAt(result.length()-1)!=' '){
                            result+=' ';
                            
                        }
                        
                        else{
                            i++;
                            continue;
                        }
                    }else if(echoOutput.charAt(i)=='\\')
                        {
                            i++;
                            if(i<echoOutput.length()){
                                result+=echoOutput.charAt(i);
                            }
                        }
                    else{
                        result+=echoOutput.charAt(i);
                    }
                }
                i++;
            }
            System.out.println(result);
        } 
        else if(splitWords[0].equals("type"))
        {

            if(builtInCommands.contains(splitWords[1]))
            {
                System.out.println(splitWords[1]+" is a shell builtin");
            }
            else{
                type(splitWords[1]);
            }
        }
        else if(splitWords[0].equals("pwd")){
            String currentDirectory = System.getProperty("user.dir");
            System.out.println(currentDirectory);
        }
        else if(splitWords[0].equals("cd")){
        CD cmd=new CD(input);
        cmd.changeDirectory();
        }
        else if(splitWords[0].equals("cat")){
         Cat cmd=new Cat(input);
         cmd.catFile();
        }
        else{
        Externalcommands cmd=new Externalcommands(input);
        cmd.execute();}
    
}
}

  public static void type(String command) {
        String pathEnv = System.getenv("PATH");
        String[] paths = pathEnv.split(System.getProperty("path.separator"));

        for (String path : paths) {
            File file = new File(path, command);
            if (file.exists() && file.canExecute()) {
                System.out.println(command + " is " + file.getAbsolutePath());
                return;
            }
        }
        System.out.println(command + ": not found");
    }
}

