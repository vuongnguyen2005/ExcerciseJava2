import java.util.Scanner;
public class Test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice1;
        while (true) {
            System.out.print("===== MENU HỆ THỐNG TUYỂN SINH =====\n" +
                    "1. Thêm học sinh\n" +
                    "2. Hiển thị danh sách\n" +
                    "3. Tính điểm và phân loại\n" +
                    "4. Tìm theo mã học sinh\n" +
                    "5. Sắp xếp theo điểm giảm dần\n" +
                    "6. Tìm học sinh nhập học tháng hiện tại\n" +
                    "7. Thống kê học sinh theo vùng miền\n" +
                    "8. Hiển thị học phí định dạng tiền tệ\n" +
                    "9. Sao chép danh sách\n" +
                    "0. Thoát\n" +
                    "===============================\n");
            System.out.print("Vui lòng nhập lựa chọn : ");
            while(true) {
                try {
                    choice1 = sc.nextInt();
                    if(choice1 >= 0 && choice1 < 10 ){
                        break;
                    }else{
                        System.out.print("Vui lòng nhập lại lựa chọn : ");
                    }
                    switch (choice1) {
                        case 1:
                         break;
                        case 2:
                         break;
                        case 3:
                         break;
                        case 4:
                         break;
                        case 5:
                         break;
                        case 6:
                         break;
                        case 7:
                         break;
                        case 8:
                         break;
                        case 9:
                         break;
                        case 0:
                         break;


                    }


                } catch (Exception e) {
                    sc.nextLine();
                    System.out.print("Bạn đã nhập sai định dạng, vui lòng nhập lại : ");

                }
            }
        }
    }
}
