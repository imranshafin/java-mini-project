import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n====== 📚 Library Management System ======");
            System.out.println("1. Add Book");
            System.out.println("2. Add Member");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Show Inventory");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter Book ID: ");
                        String id = sc.nextLine();
                        System.out.print("Enter Book Title: ");
                        String title = sc.nextLine();
                        System.out.print("Enter Author: ");
                        String author = sc.nextLine();
                        library.addBook(new Book(id, title, author));
                        System.out.println("✅ Book added successfully!");
                        break;

                    case 2:
                        System.out.print("Enter Member ID: ");
                        String mId = sc.nextLine();
                        System.out.print("Enter Member Name: ");
                        String name = sc.nextLine();
                        library.addMember(new Member(mId, name));
                        System.out.println("✅ Member added successfully!");
                        break;

                    case 3:
                        System.out.print("Enter Book ID to issue: ");
                        String bId = sc.nextLine();
                        System.out.print("Enter Member ID: ");
                        String memId = sc.nextLine();
                        library.issueBook(bId, memId);
                        System.out.println("✅ Book issued successfully!");
                        break;

                    case 4:
                        System.out.print("Enter Book ID to return: ");
                        String bookId = sc.nextLine();
                        System.out.print("Enter Member ID: ");
                        String memberId = sc.nextLine();
                        System.out.print("Enter number of days late: ");
                        int days = sc.nextInt();
                        library.returnBook(bookId, memberId, days);
                        break;

                    case 5:
                        library.showInventory();
                        break;

                    case 6:
                        System.out.println("👋 Exiting... Goodbye!");
                        break;

                    default:
                        System.out.println("❌ Invalid choice!");
                }
            } catch (Exception e) {
                System.out.println("⚠️ Error: " + e.getMessage());
            }
        } while (choice != 6);

        sc.close();
    }
}
