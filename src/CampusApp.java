import java.util.Scanner;

public class CampusApp {

    public static void main(String[] args) {

        CampusDAO dao = new CampusDAO();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- CampusDBApp ---");
            System.out.println("1. Insert Record");
            System.out.println("2. View Records");
            System.out.println("3. Delete Record");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();

                    dao.insertRecord(name, dept);
                    break;

                case 2:
                    dao.displayRecords();
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    dao.deleteRecord(id);
                    break;

                case 4:
                    System.out.println("Exiting application");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
