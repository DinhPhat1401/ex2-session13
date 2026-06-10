import java.util.ArrayList;
import java.util.List;

public class AttendanceManager implements Manage<Student> {
    private List<Student> list = new ArrayList<>();

    @Override
    public void add(Student item) {
        for (Student s : list) {
            if (s.getId() == item.getId()) {
                System.out.println("Lỗi: ID sinh viên " + item.getId() + " đã tồn tại!");
                return;
            }
        }
        list.add(item);
    }

    @Override
    public void update(int index, Student item) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId() == index) {
                list.set(i, item);
                System.out.println("Sinh viên đã được sửa thành công");
                return;
            }
        }
        System.out.println("Không tìm thấy sinh viên !");
    }

    @Override
    public void delete(int index) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId() == index) {
                list.remove(i);
                System.out.println("Đã xóa thành công sinh viên !");
                return;
            }
        }
        System.out.println("Không tìm thấy sinh viên !");
    }

    @Override
    public void display() {
        if (list.isEmpty()) {
            System.out.println("Danh sách trống.");
            return;
        }
        for (Student s : list) {
            System.out.println(s);
        }
    }
}
