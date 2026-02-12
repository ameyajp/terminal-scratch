import java.util.Arrays;
import java.util.List;


class Decision{
    private String input;

    public Decision(String input)
    {
        this.input=input;
    }

    public String exec()
    {
        String[] splitWords=this.input.split(" ");
        List<String> list=Arrays.asList(splitWords);
        String result="";
        if(list.contains(">")||list.contains("1>"))
        {
            Restdout cmd=new Restdout(input);
            cmd.redirectOutput();
        }
        else if(splitWords[0].equals("echo")){
            Echo ec=new Echo(input);
            result=ec.echoOutput();
        } 
        else if(splitWords[0].equals("type"))
        {
            Type tp = new Type(input);   
            result=tp.exec();
        }
        else if(splitWords[0].equals("pwd")){
            String currentDirectory = System.getProperty("user.dir");
            result=currentDirectory;
        }
        else if(splitWords[0].equals("cd")){
        CD cmd=new CD(input);
        cmd.changeDirectory();
        }
        else if(splitWords[0].equals("cat")){
         Cat cmd=new Cat(input);
         result=cmd.catFile();
        }
        else{
        Externalcommands cmd=new Externalcommands(input);
        try{
            result=cmd.execute();
        }
        catch(Exception e){
            System.out.println("Error executing command: "+e.getMessage());
        }
        
       }
       return result;
    }
}