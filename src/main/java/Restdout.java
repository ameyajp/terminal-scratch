import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays; // You will likely need this for exception handling

class Restdout{
    private String input;

    public Restdout(String input){
        this.input=input;
    }

    public void redirectOutput(){
        String[] splitWords=this.input.split(" ");
        int redirectIndex=-1;
        for(int i=0;i<splitWords.length;i++){
            if(splitWords[i].equals(">")||splitWords[i].equals("1>")){
                redirectIndex=i;
                break;
            }
        }
        String[] cmd=Arrays.copyOfRange(splitWords, 0, redirectIndex);
        String fileName=splitWords[redirectIndex+1];

        try{
            Decision dc=new Decision(String.join(" ", cmd));
            String result=dc.exec();
            File file=new File(fileName);
            if(!file.exists()){
                file.createNewFile();
            }
            FileWriter fw=new FileWriter(file);
            fw.write(result);
            fw.close();
            
        }
        catch(IOException e){
            System.out.println("Error writing to file: "+e.getMessage());
        }
        
    }
}