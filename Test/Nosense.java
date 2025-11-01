import org.junit.jupiter.api.Test;

import javax.imageio.IIOException;
import java.io.*;

public class Nosense {
    @Test
    public void nose(){
        File f = new File("this.txt");
        try {
            FileWriter write = new FileWriter("this.txt");
            write.write("Adeyemi is a boy");
            write.close();

        }catch (IOException e){
            e.printStackTrace();
        }


    }
}
