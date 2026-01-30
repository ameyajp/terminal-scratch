import java.util.*; 
import java.io.File;

public class CD {
   public String path;

    public CD(String cmd) {
        this.path= cmd.split(" ")[1];
    }
    public void changeDirectory() {
        File dir = new File(this.path);
        if (dir.exists() && dir.isDirectory()) {
            System.setProperty("user.dir", dir.getAbsolutePath());
        } else {
            System.out.println("cd: no such file or directory: " + path);
        }
    }
}