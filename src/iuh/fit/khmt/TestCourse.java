package iuh.fit.khmt;
import java.util.Scanner;
public class TestCourse {
	 public static void initData(CourseList list) {
	        list.addCourse(new Course("C101", "Lập trình Java", 3, "CNTT"));
	        list.addCourse(new Course("C102", "Cấu trúc dữ liệu", 4, "CNTT"));
	        list.addCourse(new Course("C103", "Mạng máy tính", 3, "Kỹ thuật"));
	        list.addCourse(new Course("C104", "Cơ sở dữ liệu", 3, "CNTT"));
	        list.addCourse(new Course("C105", "An toàn thông tin", 4, "Bảo mật"));
	    }

	    public static void main(String[] args) {
	        try (Scanner sc = new Scanner(System.in)) {
				CourseList list = new CourseList(100);
				initData(list);

				while (true) {
				    System.out.println("\n========= MENU =========");
				    System.out.println("1. Thêm khóa học");
				    System.out.println("2. Xóa khóa học");
				    System.out.println("3. Tìm theo mã khóa học");
				    System.out.println("4. Tìm theo tên khóa học (chứa)");
				    System.out.println("5. Tìm theo khoa phụ trách");
				    System.out.println("6. Sắp xếp theo tên");
				    System.out.println("7. Tìm khóa học có tín chỉ lớn nhất");
				    System.out.println("8. Khoa có nhiều khóa học nhất");
				    System.out.println("9. Hiển thị danh sách khóa học");
				    System.out.println("0. Thoát");
				    System.out.print("Chọn chức năng: ");
				    int choice = sc.nextInt();
				    sc.nextLine();

				    switch (choice) {
				        case 1 -> {
				            try {
				                System.out.print("ID: ");
				                String id = sc.nextLine();
				                System.out.print("Title: ");
				                String title = sc.nextLine();
				                System.out.print("Credit: ");
				                int credit = sc.nextInt(); sc.nextLine();
				                System.out.print("Department: ");
				                String dept = sc.nextLine();
				                Course c = new Course(id, title, credit, dept);
				                list.addCourse(c);
				            } catch (Exception e) {
				                System.out.println("Lỗi: " + e.getMessage());
				            }
				        }
				        case 2 -> {
				            System.out.print("Nhập ID cần xóa: ");
				            String id = sc.nextLine();
				            list.removeCourse(id);
				        }
				        case 3 -> {
				            System.out.print("Nhập ID cần tìm: ");
				            String id = sc.nextLine();
				            Course[] found = list.searchCourseById(id);
				            if (found.length == 0) System.out.println("Không tìm thấy.");
				            else for (Course c : found) System.out.println(c);
				        }
				        case 4 -> {
				            System.out.print("Nhập từ khóa tên: ");
				            String keyword = sc.nextLine();
				            Course[] results = list.getCourses();
				            boolean found = false;
				            for (Course c : results) {
				                if (c.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
				                    System.out.println(c);
				                    found = true;
				                }
				            }
				            if (!found) System.out.println("Không tìm thấy.");
				        }
				        case 5 -> {
				            System.out.print("Nhập khoa: ");
				            String dept = sc.nextLine();
				            Course[] results = list.searchCourseByDepartment(dept);
				            if (results.length == 0) System.out.println("Không tìm thấy.");
				            else for (Course c : results) System.out.println(c);
				        }
				        case 6 -> {
				            Course[] sorted = list.sortCourses();
				            for (Course c : sorted) System.out.println(c);
				        }
				        case 7 -> {
				            Course[] maxCourses = list.findMaxCreditCourses();
				            for (Course c : maxCourses) System.out.println(c);
				        }
				        case 8 -> {
				            String dept = list.findDepartmentWithMostCourses();
				            System.out.println("Khoa có nhiều khóa học nhất: " + dept);
				        }
				        case 9 -> {
				            Course[] all = list.getCourses();
				            for (Course c : all) System.out.println(c);
				        }
				        case 0 -> {
				            System.out.println("Thoát chương trình.");
				            return;
				        }
				        default -> System.out.println("Lựa chọn không hợp lệ.");
				    }
				}
			}
	    }
}
