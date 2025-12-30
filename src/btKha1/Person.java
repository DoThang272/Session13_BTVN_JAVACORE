package btKha1;

import java.util.Scanner;

public class Person {
    private String name;
    private String email;
    private String phone;

    public Person() {
    }

    public Person(String name, String email, String phone) {
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public  String toString(){
        return "Name: "+name+"\nEmail: "+ email+"\nSdt: "+phone+"\n";
    }
    public void inputData(Scanner sc){
        this.name = inputName(sc);
        this.email = inputEmail(sc);
        this.phone = inputSDT(sc);
    }

    public static String inputName(Scanner sc){
        System.out.print("Nhap ten: ");
        return sc.nextLine();
    }
    public static String inputEmail(Scanner sc){
        System.out.print("Nhap email: ");
        return sc.nextLine();
    }
    public static String inputSDT(Scanner sc){
        System.out.print("Nhap sdt: ");
        return sc.nextLine();
    }
}

