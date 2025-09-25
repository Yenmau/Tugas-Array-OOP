package com.mycompany.ooparraylist;

import java.util.ArrayList;
import java.util.Scanner;

public class Ooparraylist {

    static class User {
        String name;
        String pass;
        String phone;

        User(String name, String pass, String phone) {
            this.name = name;
            this.pass = pass;
            this.phone = phone;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<User> users = new ArrayList<>();
        int pilih;

        do {
            System.out.println("\n1. Input Data");
            System.out.println("2. Show Data");
            System.out.println("3. Delete Data");
            System.out.println("4. Exit");
            System.out.print("Your choice: ");
            pilih = sc.nextInt();
            sc.nextLine(); 

            switch (pilih) {
                case 1: 
                    System.out.print("Name : ");
                    String name = sc.nextLine();
                    System.out.print("Pass : ");
                    String pass = sc.nextLine();
                    System.out.print("Phone : ");
                    String phone = sc.nextLine();

                    users.add(new User(name, pass, phone));
                    System.out.println("New data is added");
                    break;

                case 2:
                    if (users.isEmpty()) {
                        System.out.println("\n| No  | Name     | Pass     | Phone          |");
                        System.out.println("|---------------------------------------------|");
                        System.out.println("|               No data exists!               |");
                    } else {
                        System.out.println("\n| No  | Name     | Pass     | Phone          |");
                        System.out.println("|---------------------------------------------|");
                        for (int i = 0; i < users.size(); i++) {
                            User u = users.get(i);
                            System.out.printf("| %-3d | %-8s | %-8s | %-13s |\n",
                                    (i + 1), u.name, u.pass, u.phone);
                        }
                    }
                    break;

                case 3: 
                    if (users.isEmpty()) {
                        System.out.println("No data to delete!");
                    } else {
                        System.out.print("Input data number to be deleted: ");
                        int delIndex = sc.nextInt();
                        sc.nextLine();
                        if (delIndex > 0 && delIndex <= users.size()) {
                            users.remove(delIndex - 1);
                            System.out.println("Data is removed");
                        } else {
                            System.out.println("Invalid number!");
                        }
                    }
                    break;

                case 4:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (pilih != 4);

        sc.close();
    }
}
