import java.util.ArrayList;
import java.util.Scanner;

public class LibraryCatalog {

    private static ArrayList<Book> books = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            showMenu();
            System.out.print("Pilih menu: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    addBook();
                    break;
                case 2:
                    showBooks();
                    break;
                case 3:
                    deleteBook();
                    break;
                case 4:
                    System.out.println("Terima kasih telah menggunakan Library Catalog.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (choice != 4);
    }

    private static void showMenu() {
        System.out.println("\n=== LIBRARY CATALOG ===");
        System.out.println("1. Tambah Buku");
        System.out.println("2. Lihat Daftar Buku");
        System.out.println("3. Hapus Buku");
        System.out.println("4. Keluar");
    }

    private static void addBook() {
        System.out.print("Masukkan judul buku  : ");
        String title = scanner.nextLine();

        System.out.print("Masukkan penulis    : ");
        String author = scanner.nextLine();

        System.out.print("Masukkan tahun terbit: ");
        int year = scanner.nextInt();
        scanner.nextLine();

        books.add(new Book(title, author, year));
        System.out.println("Buku berhasil ditambahkan!");
    }

    private static void showBooks() {
        if (books.isEmpty()) {
            System.out.println("Data buku masih kosong.");
        } else {
            System.out.println("\nDaftar Buku:");
            for (int i = 0; i < books.size(); i++) {
                Book b = books.get(i);
                System.out.println((i + 1) + ". "
                        + b.getTitle() + " | "
                        + b.getAuthor() + " | "
                        + b.getYear());
            }
        }
    }

    private static void deleteBook() {
        showBooks();
        if (!books.isEmpty()) {
            System.out.print("Masukkan nomor buku yang dihapus: ");
            int index = scanner.nextInt();
            scanner.nextLine();

            if (index > 0 && index <= books.size()) {
                books.remove(index - 1);
                System.out.println("Buku berhasil dihapus!");
            } else {
                System.out.println("Nomor buku tidak valid!");
            }
        }
    }
}
