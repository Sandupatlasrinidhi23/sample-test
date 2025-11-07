package net.javaguides.java;

public class Home {
    //// Type Casting(conversion of one data type to another data type)
    /// 
    /// P
    int age = 20;
    double d = age;

    int myAge = (int) d;

    String number = Integer.toString(age);

    // Switch Case

    void printCase() {

        switch (2) {
            case 1:
                System.out.println("case 1");
                break;
            case 2:
                System.out.println("case 2");
                break;
            case 3:
                System.out.println("case 3");
                break;
            default:
                System.out.println("default case");
        }

    }

    void showHomeMessage() {
        System.out.println("Double: " + d);
        System.out.println("Welcome to Home Class");
    }

    void displayMyInfo(String name, int age) {

        System.out.println("name:" + name);
        System.out.println("age:" + age);
    }

}
