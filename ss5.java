
import java.util.Scanner;
import java.util.regex.Pattern;

public class ss5 {
    static final int MAX = 100;
    static String[] mssvList = new String[MAX];
    static int count = 0;

    static Scanner sc = new Scanner(System.in);
    static final String MSSV_REGEX = "^B\\d{7}$";

    public static void main(String[] args) {
        int choice;
        do {
            showMenu();
            choice = readInt("Chọn chức năng: ");

            switch (choice) {
                case 1:
                    display();
                    break;
                case 2:
                    addMSSV();
                    break;
                case 3:
                    updateMSSV();
                    break;
                case 4:
                    deleteMSSV();
                    break;
                case 5:
                    searchMSSV();
                    break;
                case 0:
                    System.out.println("Đã thoát chương trình.");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 0);
    }

    static void showMenu() {
        System.out.println("\n===== QUẢN LÝ MSSV =====");
        System.out.println("1. Hiển thị danh sách MSSV");
        System.out.println("2. Thêm mới MSSV");
        System.out.println("3. Cập nhật MSSV theo index");
        System.out.println("4. Xóa MSSV");
        System.out.println("5. Tìm kiếm MSSV (Regex, không phân biệt hoa thường)");
        System.out.println("0. Thoát");
    }

    static void display() {
        if (count == 0) {
            System.out.println("Danh sách MSSV đang rỗng.");
            return;
        }
        System.out.println("Danh sách MSSV:");
        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + ". " + mssvList[i]);
        }
    }

    static void addMSSV() {
        if (count >= MAX) {
            System.out.println("Mảng đã đầy, không thể thêm.");
            return;
        }

        String mssv;
        do {
            System.out.print("Nhập MSSV mới (Bxxxxxxx): ");
            mssv = sc.nextLine();
            if (!Pattern.matches(MSSV_REGEX, mssv)) {
                System.out.println("Sai định dạng! Vui lòng nhập lại.");
            }
        } while (!Pattern.matches(MSSV_REGEX, mssv));

        mssvList[count++] = mssv;
        System.out.println("Thêm MSSV thành công.");
    }

    static void updateMSSV() {
        if (count == 0) {
            System.out.println("Danh sách rỗng, không thể cập nhật.");
            return;
        }

        int index = readInt("Nhập index cần sửa (0 - " + (count - 1) + "): ");
        if (index < 0 || index >= count) {
            System.out.println("Index không hợp lệ.");
            return;
        }

        String newMSSV;
        do {
            System.out.print("Nhập MSSV mới (Bxxxxxxx): ");
            newMSSV = sc.nextLine();
            if (!Pattern.matches(MSSV_REGEX, newMSSV)) {
                System.out.println("Sai định dạng! Vui lòng nhập lại.");
            }
        } while (!Pattern.matches(MSSV_REGEX, newMSSV));

        mssvList[index] = newMSSV;
        System.out.println("Cập nhật MSSV thành công.");
    }

    static void deleteMSSV() {
        if (count == 0) {
            System.out.println("Danh sách rỗng, không thể xóa.");
            return;
        }

        System.out.print("Nhập MSSV cần xóa: ");
        String target = sc.nextLine();

        int pos = -1;
        for (int i = 0; i < count; i++) {
            if (mssvList[i].equals(target)) {
                pos = i;
                break;
            }
        }

        if (pos == -1) {
            System.out.println("Không tìm thấy MSSV cần xóa.");
            return;
        }

        for (int i = pos; i < count - 1; i++) {
            mssvList[i] = mssvList[i + 1];
        }
        mssvList[count - 1] = null;
        count--;

        System.out.println("Xóa MSSV thành công.");
    }

    static void searchMSSV() {
        if (count == 0) {
            System.out.println("Danh sách rỗng.");
            return;
        }

        System.out.print("Nhập chuỗi cần tìm: ");
        String keyword = sc.nextLine().toLowerCase();

        boolean found = false;
        System.out.println("Kết quả tìm kiếm:");
        for (int i = 0; i < count; i++) {
            if (mssvList[i].toLowerCase().contains(keyword)) {
                System.out.println((i + 1) + ". " + mssvList[i]);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Không có MSSV phù hợp.");
        }
    }

    static int readInt(String message) {
        int value;
        while (true) {
            try {
                System.out.print(message);
                value = Integer.parseInt(sc.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số nguyên hợp lệ.");
            }
        }
    }
}
