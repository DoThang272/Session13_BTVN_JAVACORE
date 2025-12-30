package btKha1;

import java.util.LinkedList;
import java.util.Scanner;

public class PersonManagemnet {
    public static LinkedList<Person> users = new LinkedList<>();

    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        do {

            System.out.println("1. Thêm người dùng");
            System.out.println("2. Xóa người dùng");
            System.out.println("3. HIển thị danh sách người dùng");
            System.out.println("4. Thoát");
            System.out.print("Lựa chọn của bạn là: ");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice){
                case 1:
                    addPerson(sc);
                    break;
                case 2:
                    deletePerson(sc);
                    break;
                case 3:
                    displayData();
                    break;
                case 4:
                    System.exit(0);
                default:
                    System.err.println("Chỉ được nhập từ 1-4");
            }
        }while(true);

    }
    public static void addPerson(Scanner sc){
        Person p = new Person();
        System.out.println("Nhaapj thong tin nguowi dung");
        p.inputData(sc);
        users.add(p);
        System.out.println("them nguoi dung thanh cong");
    }

    public static void deletePerson(Scanner sc){
        System.out.print("Nhap email cua nguoi dung ban muon xoa: ");
        String emailDelete = sc.nextLine();
        for (Person user: users){
            if (user.getEmail().equals(emailDelete)){
                users.remove();
            }else {
                System.err.println("Khong tim thay nguoi dung");
            }
        }
    }
    public static void displayData(){
        for (Person p : users){
            System.out.println(p);
        }
    }
}
