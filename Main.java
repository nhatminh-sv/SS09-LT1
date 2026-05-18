public class Main {

    public static void main(String[] args) {

        // Tạo 3 đối tượng Student
        Student s1 = new Student("Nguyen Huy Minh",  "SV001", 3.8);
        Student s2 = new Student("Tran Phuong Uyen",  "SV002", 3.2);
        Student s3 = new Student("Le Dang Quan",   "SV003", 2.7);

        // In thông tin từng sinh viên
        System.out.println("===== DANH SÁCH SINH VIÊN =====");
        System.out.println();

        System.out.println("Sinh viên 1:");
        s1.printInfo();
        System.out.println();

        System.out.println("Sinh viên 2:");
        s2.printInfo();
        System.out.println();

        System.out.println("Sinh viên 3:");
        s3.printInfo();
        System.out.println();

        // In tổng số sinh viên — gọi qua tên lớp
        System.out.println("================================");
        System.out.println("Tổng số sinh viên đã tạo: "
                + Student.getCount());
        System.out.println("================================");

        // Kiểm tra GPA không hợp lệ (bonus)
        System.out.println();
        System.out.println("--- Kiểm tra GPA không hợp lệ ---");
        Student s4 = new Student("Pham Van D", "SV004", 5.0);
        s4.printInfo();

        System.out.println();
        System.out.println("Tổng số sinh viên sau khi thêm: "
                + Student.getCount());
    }
}