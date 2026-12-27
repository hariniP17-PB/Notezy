

import java.io.Serializable;
public final class Note implements Serializable {
    private final int noteId;
    private final String title;
    private final String description;
    private final String category;
    public Note(int id,String title,String description,String category){
       this.noteId=id;
       this.title=title;
       this.description=description;
       this.category=category;
    }
    public int getNoteId(){
        return noteId;
    }
    public String getTitle(){
        return title;
    }
    public String getDescription(){
        return description;
    }
    public String getCategory(){
        return category;
    }
    public String toString(){
        return noteId + " " + title + " " + description + " " + category;
    }
}
