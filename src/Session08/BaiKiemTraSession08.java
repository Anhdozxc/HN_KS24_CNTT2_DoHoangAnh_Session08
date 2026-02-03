package Session08;

import java.util.Scanner;

// Lớp Student
class Student {

    private String id;
    private String name;
    private double score;

    // Constructor không tham số
    public Student() {
    }

    // Constructor đầy đủ tham số
    public Student(String id, String name, double score) {
        this.id = id;
        this.name = name;
        this.score = score;
    }

    // Getter & Setter
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    // Phương thức trả về học lực
    public String getRank() {
        if (score >= 8.0) {
            return "Gioi";
        } else if (score >= 6.5) {
            return "Kha";
        } else {
            return "Trung Binh";
        }
    }

    // Phương thức hiển thị thông tin
    public String hienThiThongTin() {
        return "Ma SV: " + id +
                " | Ten: " + name +
                " | Diem: " + score +
                " | Hoc luc: " + getRank();
    }
}

public class BaiKiemTraSession08 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Student[] students = new Student[100];
        int count = 0;
        int choice;

        do {
            System.out.println("===== QUẢN LÝ ĐIỂM SINH VIÊN =====");
            System.out.println("1. Mời bạn nhap danh sach sinh vien");
            System.out.println("2. Hien thi danh sach sinh vien");
            System.out.println("3. Tim kiem sinh vien theo hoc luc");
            System.out.println("4. Sap xep theo diem giam dan");
            System.out.println("5. Thoat");
            System.out.println("=================================");
            System.out.print("Chọn chức năng: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Mời bạn nhập số lượng sinh viên: ");
                    int n = sc.nextInt();
                    sc.nextLine();

                    for (int i = 0; i < n; i++) {
                        System.out.println("Moi ban nhap sinh vien thu " + (i + 1));

                        System.out.print("Ma sinh vien: ");
                        String id = sc.nextLine(); // validate đơn giản

                        System.out.print("Ten sinh vien: ");
                        String name = sc.nextLine();

                        System.out.print("Diem trung binh: ");
                        double score = sc.nextDouble();
                        sc.nextLine();

                        students[count] = new Student(id, name, score);
                        count++;
                    }
                    break;

                case 2:
                    System.out.println("Danh sach sinh vien:");
                    for (int i = 0; i < count; i++) {
                        System.out.println(students[i].hienThiThongTin());
                    }
                    break;

                case 3:
                    System.out.print("Ban hay nhap hoc luc can tim (Gioi/Kha/Trung Binh): ");
                    String rank = sc.nextLine();

                    for (int i = 0; i < count; i++) {
                        if (students[i].getRank().equals(rank)) {
                            System.out.println(students[i].hienThiThongTin());
                        }
                    }
                    break;

                case 4:
                    // Sắp xếp theo điểm giảm dần
                    for (int i = 0; i < count - 1; i++) {
                        for (int j = i + 1; j < count; j++) {
                            if (students[i].getScore() < students[j].getScore()) {
                                Student temp = students[i];
                                students[i] = students[j];
                                students[j] = temp;
                            }
                        }
                    }
                    System.out.println("Da sap xep theo diem giam dan.");
                    break;

                case 5:
                    System.out.println("Thoát chương trình.");
                    break;

                default:
                    System.out.println("Lụa chọn không hợp lệ.");
            }

        } while (choice != 5);
    }
}
