import java.util.ArrayList;
import java.util.Scanner;

public class PersonalOrganizer {

    private static ArrayList<Task> tasks = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            showMenu();
            System.out.print("Pilih menu: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // membersihkan buffer

            switch (choice) {
                case 1:
                    addTask();
                    break;
                case 2:
                    showTasks();
                    break;
                case 3:
                    deleteTask();
                    break;
                case 4:
                    System.out.println("Terima kasih telah menggunakan Personal Organizer.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }

        } while (choice != 4);
    }

    private static void showMenu() {
        System.out.println("\n=== PERSONAL ORGANIZER ===");
        System.out.println("1. Tambah Tugas");
        System.out.println("2. Lihat Daftar Tugas");
        System.out.println("3. Hapus Tugas");
        System.out.println("4. Keluar");
    }

    private static void addTask() {
        System.out.print("Masukkan deskripsi tugas: ");
        String desc = scanner.nextLine();
        tasks.add(new Task(desc));
        System.out.println("Tugas berhasil ditambahkan!");
    }

    private static void showTasks() {
        if (tasks.isEmpty()) {
            System.out.println("Belum ada tugas.");
        } else {
            System.out.println("\nDaftar Tugas:");
            for (int i = 0; i < tasks.size(); i++) {
                System.out.println((i + 1) + ". " + tasks.get(i).getDescription());
            }
        }
    }

    private static void deleteTask() {
        showTasks();
        if (!tasks.isEmpty()) {
            System.out.print("Masukkan nomor tugas yang akan dihapus: ");
            int index = scanner.nextInt();
            scanner.nextLine();

            if (index > 0 && index <= tasks.size()) {
                tasks.remove(index - 1);
                System.out.println("Tugas berhasil dihapus!");
            } else {
                System.out.println("Nomor tugas tidak valid!");
            }
        }
    }
}
