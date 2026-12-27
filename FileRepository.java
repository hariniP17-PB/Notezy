
import java.io.*;
import java.util.List;
import java.util.ArrayList;
public class FileRepository{
    private final File myFile=new File("notezy.dat");
    public void save(List<Note> notes){
       try {
            FileOutputStream fos=new FileOutputStream(myFile);
            ObjectOutputStream oos=new ObjectOutputStream(fos);
            oos.writeObject(notes);
            oos.close();
            fos.close();
        }catch(IOException e){
            System.out.println("Error saving notes");
        }
    }
    public List<Note>load(){
       try {
            FileInputStream fis=new FileInputStream(myFile);
            ObjectInputStream ois=new ObjectInputStream(fis);
            List<Note>notes=(List<Note>)
            ois.readObject();
            ois.close();
            fis.close();
            return notes;
        }catch(IOException|ClassNotFoundException e){
        }
        return new ArrayList<Note>();
    }
}
