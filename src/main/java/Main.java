import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        // TODO: Uncomment the code below to pass the first stage
        while(true){
        System.out.print("$ ");
        Scanner scanner=new Scanner(System.in);
        String input=scanner.nextLine();
        if(input.equals("exit")){break;}
        else if(input.split(" ")[0].equals("echo")){
            String echoOutput=input.substring(5);
            System.out.println(echoOutput);
        } 
        else if(input.split(" ")[0].equals("type"))
        {
            String typeOutput=input.substring(5);
            if(input.split(" ")[1].equals("echo")||input.split(" ")[1].equals("type")||input.split(" ")[1].equals("exit"))
            {
                System.out.println(input.split(" ")[1]+" is a shell builtin");
            }
            else{
                System.out.println(input.split(" ")[1]+": not found");
            }
        }
        else{
        System.out.println(input+": command not found");}
    
}
}
}
