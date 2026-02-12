import java.util.*; 
import java.io.File;
import java.io.FileWriter;  

class Echo{
    private String input;

    public Echo(String input)
    {
        this.input=input;
    }

    public String echoOutput(){
        String echoOutput=this.input.substring(5);
            int i=0;
            String result="";
            List<String> tokens=Shelltokenizer.tokenize(echoOutput);
            for(String token:tokens){
                result+=token;
                if(i!=tokens.size()-1){
                    result+=" ";
                }
                i++;
            }
            return result;
    }
}