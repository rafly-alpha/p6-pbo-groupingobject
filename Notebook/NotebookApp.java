import java.util.ArrayList;
import java.util.Scanner;

public class NotebookApp {

    private static ArrayList<Note> notes = new ArrayList<>();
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
                    addNote();
                    break;
                case 2:
                    showNotes();
                    break;
                case 3:
                    deleteNote();
                    break;
                case 4:
                    System.out.println("Keluar dari Notebook App.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (choice != 4);
    }

    private static void showMenu() {
        System.out.println("\n=== NOTEBOOK APP ===");
        System.out.println("1. Tambah Catatan");
        System.out.println("2. Lihat Catatan");
        System.out.println("3. Hapus Catatan");
        System.out.println("4. Keluar");
    }

    private static void addNote() {
        System.out.print("Masukkan judul catatan : ");
        String title = scanner.nextLine();

        System.out.print("Masukkan isi catatan   : ");
        String content = scanner.nextLine();

        notes.add(new Note(title, content));
        System.out.println("Catatan berhasil ditambahkan!");
    }

    private static void showNotes() {
        if (notes.isEmpty()) {
            System.out.println("Belum ada catatan.");
        } else {
            System.out.println("\nDaftar Catatan:");
            for (int i = 0; i < notes.size(); i++) {
                Note n = notes.get(i);
                System.out.println((i + 1) + ". " + n.getTitle());
                System.out.println("   " + n.getContent());
            }
        }
    }

    private static void deleteNote() {
        showNotes();
        if (!notes.isEmpty()) {
            System.out.print("Masukkan nomor catatan yang dihapus: ");
            int index = scanner.nextInt();
            scanner.nextLine();

            if (index > 0 && index <= notes.size()) {
                notes.remove(index - 1);
                System.out.println("Catatan berhasil dihapus!");
            } else {
                System.out.println("Nomor catatan tidak valid!");
            }
        }
    }
}
