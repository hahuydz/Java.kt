import java.util.Scanner;

public class QuanLyMSSV {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] mssv = new String[100];
        int count = 0;
        int choice;

        do {
            System.out.println("\n===== MENU QUẢN LÝ MSSV =====");
            System.out.println("1. Hiển thị danh sách MSSV");
            System.out.println("2. Thêm MSSV");
            System.out.println("3. Cập nhật MSSV theo index");
            System.out.println("4. Xóa MSSV");
            System.out.println("5. Tìm kiếm MSSV");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");

            choice = sc.nextInt();
            sc.nextLine(); // chống trôi lệnh

            switch (choice) {

                case 1:
                    if (count == 0) {
                        System.out.println("Danh sách MSSV rỗng!");
                    } else {
                        for (int i = 0; i < count; i++) {
                            System.out.println((i + 1) + ". " + mssv[i]);
                        }
                    }
                    break;

                case 2:
                    if (count >= 100) {
                        System.out.println("Mảng đã đầy!");
                        break;
                    }

                    String newMSSV;
                    do {
                        System.out.print("Nhập MSSV mới: ");
                        newMSSV = sc.nextLine();
                    } while (newMSSV.isEmpty()); // chỉ kiểm tra rỗng

                    mssv[count] = newMSSV;
                    count++;
                    System.out.println("Thêm MSSV thành công!");
                    break;

                case 3:
                    if (count == 0) {
                        System.out.println("Danh sách rỗng!");
                        break;
                    }

                    System.out.print("Nhập index cần sửa (0 -> " + (count - 1) + "): ");
                    int index = sc.nextInt();
                    sc.nextLine();

                    if (index < 0 || index >= count) {
                        System.out.println("Index không hợp lệ!");
                        break;
                    }

                    String updateMSSV;
                    do {
                        System.out.print("Nhập MSSV mới: ");
                        updateMSSV = sc.nextLine();
                    } while (updateMSSV.isEmpty());

                    mssv[index] = updateMSSV;
                    System.out.println("Cập nhật thành công!");
                    break;

                case 4:
                    if (count == 0) {
                        System.out.println("Danh sách rỗng!");
                        break;
                    }

                    System.out.print("Nhập MSSV cần xóa: ");
                    String deleteMSSV = sc.nextLine();

                    int pos = -1;
                    for (int i = 0; i < count; i++) {
                        if (mssv[i].equalsIgnoreCase(deleteMSSV)) {
                            pos = i;
                            break;
                        }
                    }

                    if (pos == -1) {
                        System.out.println("Không tìm thấy MSSV!");
                    } else {
                        for (int i = pos; i < count - 1; i++) {
                            mssv[i] = mssv[i + 1];
                        }
                        count--;
                        System.out.println("Xóa MSSV thành công!");
                    }
                    break;

                case 5:
                    if (count == 0) {
                        System.out.println("Danh sách rỗng!");
                        break;
                    }

                    System.out.print("Nhập chuỗi cần tìm: ");
                    String key = sc.nextLine().toLowerCase();

                    boolean found = false;
                    for (int i = 0; i < count; i++) {
                        if (mssv[i].toLowerCase().contains(key)) {
                            System.out.println(mssv[i]);
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("Không có MSSV phù hợp!");
                    }
                    break;

                case 0:
                    System.out.println("Thoát chương trình!");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }

        } while (choice != 0);

        sc.close();
    }
}
