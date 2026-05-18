public class Student {

    // Hằng số — final, static
    public static final double MIN_GPA = 0.0;
    public static final double MAX_GPA = 4.0;

    // Biến đếm số sinh viên — static
    private static int count = 0;

    // Thuộc tính private
    private String name;
    private String id;
    private double gpa;

    // Constructor có tham số
    public Student(String name, String id, double gpa) {

        // Dùng this phân biệt thuộc tính và tham số
        this.name = name;
        this.id   = id;

        // Kiểm tra GPA hợp lệ
        if (gpa >= MIN_GPA && gpa <= MAX_GPA) {
            this.gpa = gpa;
        } else {
            System.out.println("⚠️  GPA không hợp lệ! " +
                    "Gán mặc định = " + MIN_GPA);
            this.gpa = MIN_GPA;
        }

        // Tăng biến đếm mỗi khi tạo object mới
        count++;
    }

    // Getter
    public String getName()  { return name; }
    public String getId()    { return id; }
    public double getGpa()   { return gpa; }

    // Lấy tổng số sinh viên — static
    public static int getCount() { return count; }

    // In thông tin sinh viên
    public void printInfo() {
        System.out.println("+--------------------------------+");
        System.out.println("  Mã SV    : " + id);
        System.out.println("  Họ tên   : " + name);
        System.out.printf ("  GPA      : %.2f%n", gpa);
        System.out.println("  Xếp loại : " + getRank());
        System.out.println("+--------------------------------+");
    }

    // Xếp loại theo GPA (bonus)
    private String getRank() {
        if      (gpa >= 3.6) return "Xuất sắc";
        else if (gpa >= 3.2) return "Giỏi";
        else if (gpa >= 2.5) return "Khá";
        else if (gpa >= 2.0) return "Trung bình";
        else                 return "Yếu";
    }
}