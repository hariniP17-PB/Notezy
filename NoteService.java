
import java.util.List;
public class NoteService{
    private final FileRepository repo=new FileRepository();
    public void create(Note note){
        List<Note>notes=repo.load();
        if(isExists(note.getNoteId())) {
            System.out.println("Note ID already exists");
            return;
        }
        notes.add(note);
        repo.save(notes);
        System.out.println("Note created successfully");
    }
    public void view(){
        List<Note> notes=repo.load();
        if(notes.isEmpty()){
            System.out.println("No notes available");
            return;
        }
        for(Note each:notes){
            System.out.println(each);
        }
    }
    public void update(int id,String title,String description,String category) {
        List<Note>notes=repo.load();
        for(int i=0;i<notes.size();i++){
            if(notes.get(i).getNoteId()==id){
                Note newNote=new Note(id,title,description,category);
                notes.set(i, newNote);
                repo.save(notes);
                System.out.println("Note updated successfully");
                return;
            }
        }
        System.out.println("Note ID doesn't exist");
    }
    public void delete(int id) {
        List<Note>notes=repo.load();
        for(int i=0;i<notes.size();i++){
            if(notes.get(i).getNoteId()==id){
                notes.remove(i);
                repo.save(notes);
                System.out.println("Note deleted successfully");
                return;
            }
        }

        System.out.println("Note ID doesn't exist");
    }
    public boolean isExists(int id){
        List<Note>notes=repo.load();
        for (Note each:notes){
            if(each.getNoteId()==id){
                return true;
            }
        }
        return false;
    }
}
