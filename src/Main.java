import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        AttendanceManager manager = new AttendanceManager();
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("*************** MENU QUẢN LÝ ĐIỂM DANH ***************");
            System.out.println("1. Thêm sinh viên");
            System.out.println("2. Sửa sinh viên");
            System.out.println("3. Xóa sinh viên");
            System.out.println("4. Hiển thị danh sách sinh viên");
            System.out.println("5. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số hợp lệ!");
                continue;
            }
            switch (choice) {
                case 1:
                    int addId;
                    while (true) {
                        System.out.print("Nhập ID sinh viên: ");
                        try {
                            addId = Integer.parseInt(scanner.nextLine());
                            break;
                        } catch (NumberFormatException e) {
                            System.out.println("ID phải là số nguyên!");
                        }
                    }
                    System.out.print("Nhập tên sinh viên: ");
                    String addName = scanner.nextLine();
                    manager.add(new Student(addId, addName));
                    break;
                case 2:
                    int updateId;
                    while (true) {
                        System.out.print("Nhập ID sinh viên cần sửa: ");
                        try {
                            updateId = Integer.parseInt(scanner.nextLine());
                            break;
                        } catch (NumberFormatException e) {
                            System.out.println("ID phải là số nguyên!");
                        }
                    }
                    System.out.print("Nhập tên sinh viên mới: ");
                    String updateName = scanner.nextLine();
                    manager.update(updateId, new Student(updateId, updateName));
                    break;
                case 3:
                    int deleteId;
                    while (true) {
                        System.out.print("Nhập ID sinh viên cần xóa: ");
                        try {
                            deleteId = Integer.parseInt(scanner.nextLine());
                            break;
                        } catch (NumberFormatException e) {
                            System.out.println("ID phải là số nguyên!");
                        }
                    }
                    manager.delete(deleteId);
                    break;
                case 4:
                    manager.display();
                    break;
                case 5:
                    System.out.println("Tạm biệt!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ, vui lòng chọn lại!");
            }
        }
    }
}