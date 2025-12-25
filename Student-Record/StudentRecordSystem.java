import java.util.ArrayList;
import java.util.Scanner;

public class StudentRecordSystem {

    private static ArrayList<Student> students = new ArrayList<>();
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
                    addStudent();
                    break;
                case 2:
                    showStudents();
                    break;
                case 3:
                    deleteStudent();
                    break;
                case 4:
                    System.out.println("Keluar dari Student Record System.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (choice != 4);
    }

    private static void showMenu() {
        System.out.println("\n=== STUDENT RECORD SYSTEM ===");
        System.out.println("1. Tambah Data Mahasiswa");
        System.out.println("2. Tampilkan Data Mahasiswa");
        System.out.println("3. Hapus Data Mahasiswa");
        System.out.println("4. Keluar");
    }

    private static void addStudent() {
        System.out.print("Masukkan Nama   : ");
        String name = scanner.nextLine();

        System.out.print("Masukkan NIM    : ");
        String nim = scanner.nextLine();

        System.out.print("Masukkan Jurusan: ");
        String major = scanner.nextLine();

        students.add(new Student(name, nim, major));
        System.out.println("Data mahasiswa berhasil ditambahkan!");
    }

    private static void showStudents() {
        if (students.isEmpty()) {
            System.out.println("Data mahasiswa masih kosong.");
        } else {
            System.out.println("\nDaftar Mahasiswa:");
            for (int i = 0; i < students.size(); i++) {
                Student s = students.get(i);
                System.out.println((i + 1) + ". "
                        + s.getName() + " | "
                        + s.getNim() + " | "
                        + s.getMajor());
            }
        }
    }

    private static void deleteStudent() {
        showStudents();
        if (!students.isEmpty()) {
            System.out.print("Masukkan nomor mahasiswa yang dihapus: ");
            int index = scanner.nextInt();
            scanner.nextLine();

            if (index > 0 && index <= students.size()) {
                students.remove(index - 1);
                System.out.println("Data mahasiswa berhasil dihapus!");
            } else {
                System.out.println("Nomor tidak valid!");
            }
        }
    }
}
