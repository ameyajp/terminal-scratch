import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        // TODO: Uncomment the code below to pass the first stage
        while(true){
        System.out.print("$ ");
        Scanner scanner=new Scanner(System.in);
        String input=scanner.nextLine();
        if(input.equals("exit")){break;}
        if(input.split(" ")[0].equals("echo")){
            String echoOutput=input.substring(5);
            System.out.println(echoOutput);
        } 
        else{
        System.out.println(input+": command not found");}
    }
}
}
