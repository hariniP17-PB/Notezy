
import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        NoteService service=new NoteService();
        Scanner sc=new Scanner(System.in);
        int choice = 0;
        do {
            System.out.println("\nWelcome to Notezy");
            System.out.println("1. Create Note");
            System.out.println("2. View Notes");
            System.out.println("3. Update Note");
            System.out.println("4. Delete Note");
            System.out.println("Any other number to Exit");
            System.out.println("Enter your choice:");
            choice=sc.nextInt();
            int id;
            switch(choice){
                case 1:
                    System.out.println("Enter note ID:");
                    id=sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter title:");
                    String title=sc.nextLine();
                    System.out.println("Enter description:");
                    String description=sc.nextLine();
                    System.out.println("Enter category:");
                    String category=sc.nextLine();
                    Note note=new Note(id, title, description, category);
                    service.create(note);
                    break;
                case 2:
                    service.view();
                    break;
                case 3:
                    System.out.println("Enter note ID to update:");
                    id=sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter new title:");
                    title=sc.nextLine();
                    System.out.println("Enter new description:");
                    description=sc.nextLine();
                    System.out.println("Enter new category:");
                    category=sc.nextLine();
                    service.update(id, title, description, category);
                    break;
                case 4:
                    System.out.println("Enter note ID to delete:");
                    id=sc.nextInt();
                    service.delete(id);
                    break;
                default:
                    System.out.println("Thank you for using Notezy");
                    return;
            }

        } while(true);
    }
}
