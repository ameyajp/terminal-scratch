import java.util.*; 
import java.io.File;

public class CD {
   public String path;

    public CD(String cmd) {
        this.path= cmd.split(" ")[1];
    }
    public void changeDirectoryAbsolute() {
        File dir = new File(this.path);
        if (dir.exists() && dir.isDirectory()) {
            System.setProperty("user.dir", dir.getAbsolutePath());
        } else {
            System.out.println("cd: "+ this.path+": No such file or directory");
        }
    }
    public void changeDirectoryRelative() {
        
        if( this.path.startsWith("..")){
            String[] parts = this.path.split(File.separator);
            for(int i=0;i<parts.length;i++){
               String currentDir = System.getProperty("user.dir");
            File parentDir = new File(currentDir).getParentFile();
            if (parentDir != null && parentDir.exists() && parentDir.isDirectory()) {
                System.setProperty("user.dir", parentDir.getAbsolutePath());
            } else {
                System.out.println("cd: "+ this.path+": No such file or directory");
                return;
            }
        }
        }
        else if(this.path.startsWith(".")){
            String currentDirectory = System.getProperty("user.dir");
            String newDir= this.path.replace(".", currentDirectory);
            System.setProperty("user.dir", newDir);
            return;
        }
        else{
           String currentDir = System.getProperty("user.dir");
             System.setProperty("user.dir", currentDir + File.separator + this.path);
             return;
        }
        
    }
    public void changeDirectory() {
        if (this.path.startsWith("/")) {
            changeDirectoryAbsolute();
        } 
        else if(this.path.equals("~")){
            String userHome = System.getProperty("user.home");
            System.setProperty("user.dir", userHome);
        }
        else {
            changeDirectoryRelative();  }
    }
}