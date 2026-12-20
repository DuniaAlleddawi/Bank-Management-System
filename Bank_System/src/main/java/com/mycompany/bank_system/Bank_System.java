package com.mycompany.bank_system;

import java.util.Scanner;

public class Bank_System {

    public static void main(String[] args) {

        int index = 0;
        int[] accountNum = new int[100];
        String[] usernam = new String[100];
        String[] addres = new String[100];
        int[] idNum = new int[100];
        double[] amoun = new double[100];
        boolean[] running = new boolean[100];

        System.err.println("            *-----------------------------------------------------*");
        System.err.println("            |                                                     |");
        System.err.println("            |               lOGIC WITH BANK SYSTEM  > <           |");
        System.err.println("            |                                        ^            |");
        System.err.println("            *-----------------------------------------------------*");

        Mainlest(accountNum, usernam, addres, idNum, amoun, running, index);

    }

    public static void Mainlest(int[] accountNum, String[] usernam, String[] addres, int[] idNum, double[] amoun,
            boolean[] running, int index) {
        Scanner input = new Scanner(System.in);

        System.err.print("\n\n*---------------Main Lest----------------------*\n"
                + "1- Log in as Admin\n"
                + "2- Log in as a User\n"
                + "3- Exit.\n"
                + "Enter your choice : ");

        int choice = input.nextInt();
        switch (choice) {
            case 1:
                Admin(accountNum, usernam, addres, idNum, amoun, running, index);
                break;
            case 2:
                User(accountNum, usernam, addres, idNum, amoun, running, index);
                break;
            case 3:
                System.err.println("   <<<<<<< bye ! >>>>>>>");
                System.exit(0);
                break;
        }
    }

    public static void Admin(int[] accountNum, String[] usernam, String[] addres, int[] idNum, double[] amoun,
            boolean[] running, int index) {
        Scanner input = new Scanner(System.in);

        do {
            System.err.print("\n*----- Login as Admin --------------------------*\n");
            System.out.print("Enter UserName : ");
            String username = input.next();
            System.out.print("Enter Password : ");
            int password = input.nextInt();
            if (username.equalsIgnoreCase("admin") && password == 123456) {

                Adminlest(accountNum, usernam, addres, idNum, amoun, running, index);
                System.out.println();
                break;
            } else {
                System.err.print("\nInvaild ! \n\n1. Try Agin\n2. Back to main Lest\nEnter your choice :");
                int choice = input.nextInt();
                switch (choice) {
                    case 1:
                        Admin(accountNum, usernam, addres, idNum, amoun, running, index);
                        break;
                    case 2:
                        Mainlest(accountNum, usernam, addres, idNum, amoun, running, index);
                        break;
                }
            }
        } while (true);
    }

    public static void Adminlest(int[] accountNum, String[] usernam, String[] addres, int[] idNum, double[] amoun,
            boolean[] running, int index) {
        Scanner input = new Scanner(System.in);

        System.err.print("\n*---------------The Users--------------------*\n"
                + "1. Add User\n"
                + "2. Show User\n"
                + "3. Search for User\n"
                + "4. Modification of User data\n"
                + "5. Delete User\n"
                + "6. Exit\n"
                + "7.Main lest\n"
                + "Enter your choice : ");
        do {
            int choice = input.nextInt();
            switch (choice) {
                case 1:
                    AddUser(accountNum, usernam, addres, idNum, amoun, running, index);
                    break;
                case 2:
                    ShowUser(accountNum, usernam, addres, idNum, amoun, running, index);
                    break;
                case 3:
                    SearchforUser(accountNum, usernam, addres, idNum, amoun, running, index);
                    break;
                case 4:
                    ModificationOfUserData(accountNum, usernam, addres, idNum, amoun, running, index);
                    break;
                case 5:
                    DeleteUser(accountNum, usernam, addres, idNum, amoun, running, index);
                    break;
                case 6:
                    Adminlest(accountNum, usernam, addres, idNum, amoun, running, index);
                    break;
                case 7:
                    Mainlest(accountNum, usernam, addres, idNum, amoun, running, index);
                    break;
                default:
                    System.err.println("Invalid choice. Please try again.");
            }

        } while (true);
    }
    // The Users

    public static void TheUsers(int[] accountNum, String[] usernam, String[] addres, int[] idNum, double[] amoun,
            boolean[] running, int index) {
        Scanner input = new Scanner(System.in);

        do {
            System.err.print("\n*---------------The Users--------------------*\n"
                    + "1. Add User\n"
                    + "2. Show User\n"
                    + "3. Search for User\n"
                    + "4. Modification of User data\n"
                    + "5. Delete User\n"
                    + "6. Exit\n"
                    + "Enter your choice : ");
            int choice = input.nextInt();
            switch (choice) {
                case 1:
                    AddUser(accountNum, usernam, addres, idNum, amoun, running, index);
                    break;
                case 2:
                    ShowUser(accountNum, usernam, addres, idNum, amoun, running, index);
                    break;
                case 3:
                    SearchforUser(accountNum, usernam, addres, idNum, amoun, running, index);
                    break;
                case 4:
                    ModificationOfUserData(accountNum, usernam, addres, idNum, amoun, running, index);
                    break;
                case 5:
                    DeleteUser(accountNum, usernam, addres, idNum, amoun, running, index);
                    break;
                case 6:
                    Adminlest(accountNum, usernam, addres, idNum, amoun, running, index);
                    break;
                default:
                    System.err.println("Invalid choice. Please try again.");
            }
        } while (true);
    }

    public static void AddUser(int[] accountNum, String[] usernam, String[] addres, int[] idNum, double[] amoun,
            boolean[] running, int index) {
        Scanner input = new Scanner(System.in);

        System.err.print("\n*-------------- Add User---------------------*\n");

        System.out.print("Enter the account Number     :");
        accountNum[index] = input.nextInt();
        input.nextLine();
        System.out.print("Enter the User name     : ");
        usernam[index] = input.nextLine();
        System.out.print("Enter the ID User       : ");
        idNum[index] = input.nextInt();
        System.out.print("Enter the address         : ");
        addres[index] = input.nextLine();
        System.out.print("Enter the amount of money : ");
        amoun[index] = input.nextDouble();
        index++;

        System.err.print("\n1. Add another User\n2. Return to The User Lest\nEnter your choice : ");
        int choice = input.nextInt();
        if (choice == 1) {
            AddUser(accountNum, usernam, addres, idNum, amoun, running, index);
        } else {
            TheUsers(accountNum, usernam, addres, idNum, amoun, running, index);
        }
    }

    public static void ShowUser(int[] accountNum, String[] usernam, String[] addres, int[] idNum, double[] amoun,
            boolean[] running, int index) {
        Scanner input = new Scanner(System.in);

        System.err.println("\n*---------------Show User-------------------*\n");
        for (int i = 0; i < usernam.length; i++) {
            if (usernam[i] != null) {
                System.err.println(
                        "\n Aconut namber    :" + accountNum[i]
                                + "\n   User name     : " + usernam[i]
                                + "\n ID number       : " + idNum[i]
                                + "\n Address         : " + addres[i]
                                + "\n Amount of money : " + amoun[i]);
                if (running[i] == true) {
                    System.out.println("  bank account is : " + accountNum[i]);
                }

            } else if (usernam[i] == null) {
                continue;

            } else {
                System.err.println("There is no User !\n");
                break;
            }
        }
    }

    public static void SearchforUser(int[] accountNum, String[] usernam, String[] addres, int[] idNum, double[] amoun,
            boolean[] running, int index) {
        Scanner input = new Scanner(System.in);
        System.err.println("\n*--------------- Search for User -----------------------*\n");
        System.out.print("Enter the User accountNum  : ");
        int account_Num = input.nextInt();
        boolean accountFound = false;
        for (int i = 0; i < accountNum.length; i++) {
            if (accountNum[i] == account_Num) {
                System.out.println(
                        "\n   User name     : " + usernam[i]
                                + "\n   ID number       : " + idNum[i]
                                + "\n   Address         : " + addres[i]
                                + "\n   Amount of money : " + amoun[i] + "\n");
                accountFound = true;
                break;
            }
        }
        if (!accountFound) {
            System.err.println("\nError: This accountNum not found.");
        }

        System.err.print("\n1. Search for User\n2. Return to The Users Lest\n Enter your choice : ");
        int choice = input.nextInt();

        if (choice == 1) {
            SearchforUser(accountNum, usernam, addres, idNum, amoun, running, index);
        } else {
            TheUsers(accountNum, usernam, addres, idNum, amoun, running, index);
        }
    }

    public static void ModificationOfUserData(int[] accountNum, String[] usernam, String[] addres, int[] idNum,
            double[] amoun, boolean[] running, int index) {
        Scanner input = new Scanner(System.in);
        System.err.println("\n*------------ Modification Of User Data ---------------*\n ");
        System.out.print("Enter the User accountNum  : ");
        int account_Num = input.nextInt();
        boolean accountFound = false;
        for (int i = 0; i < accountNum.length; i++) {
            if (accountNum[i] == account_Num) {
                System.out.print("New User name is    : ");
                usernam[i] = input.nextLine();
                usernam[i] = input.nextLine();
                System.out.print("New IDentity is       : ");
                idNum[i] = input.nextInt();
                input.nextLine();
                System.out.print("New Address is        : ");
                addres[i] = input.nextLine();

                System.out.print("New Amount of mony is : ");
                amoun[i] = input.nextInt();
                amoun[i] = input.nextInt();
                accountFound = true;
                break;
            }
        }
        if (!accountFound) {
            System.err.println("Error: This acountNum not found.");
        }
        System.err.print("\n1. Search for User\n2. Return to The User Lest\nEnter your choice : ");
        int choice = input.nextInt();
        if (choice == 1) {
            ModificationOfUserData(accountNum, usernam, addres, idNum, amoun, running, index);
        } else {
            TheUsers(accountNum, usernam, addres, idNum, amoun, running, index);

        }
    }

    public static void DeleteUser(int[] accountNum, String[] usernam, String[] addres, int[] idNum, double[] amoun,
            boolean[] running, int index) {
        Scanner input = new Scanner(System.in);

        System.err.println("\n*----- Delete User -----------------------------*\n");
        System.out.print("Enter the User accountNum : ");
        int account_Num = input.nextInt();
        boolean accountFound = false;
        for (int i = 0; i < accountNum.length; i++) {
            if (accountNum[i] == account_Num) {
                usernam[i] = null;
                idNum[i] = 0;
                addres[i] = null;
                amoun[i] = 0;
                accountFound = true;
                break;
            }
        }
        if (!accountFound) {
            System.err.println("Error: This accountNum  not found.");
        }

        System.err.print("\n1. Delete User\n2. Return to The User Lest\nEnter your choice : ");
        int choice = input.nextInt();
        if (choice == 1) {
            DeleteUser(accountNum, usernam, addres, idNum, amoun, running, index);
        } else {
            TheUsers(accountNum, usernam, addres, idNum, amoun, running, index);
        }
    }

    public static void User(int[] accountNum, String[] usernam, String[] addres, int[] idNum, double[] amoun,
            boolean[] running, int index) {
        Scanner input = new Scanner(System.in);

        System.err.println("\n*-------------User---------------------------*");
        System.out.print("Enter the User accountNum  : ");
        int account_Num = input.nextInt();
        boolean accountFound = false;
        int iOfAcount = 0;
        for (int i = 0; i < accountNum.length; i++) {
            if (accountNum[i] == account_Num) {
                accountFound = true;
                iOfAcount = i;
                UserList(accountNum, usernam, addres, idNum, amoun, running, index);
                break;
            }
        }
        if (!accountFound) {
            System.err.println("\nError: This accountNum not found.");
        }
        System.err.print("\n1. Try again\n2. Return to The main Lest\nEnter your choice : ");
        int choice = input.nextInt();
        if (choice == 1) {
            User(accountNum, usernam, addres, idNum, amoun, running, index);
        } else {
            Mainlest(accountNum, usernam, addres, idNum, amoun, running, index);
        }
    }

    public static void UserList(int[] accountNum, String[] usernam, String[] addres, int[] idNum, double[] amoun,
            boolean[] running, int index) {
        Scanner input = new Scanner(System.in);

        System.err.println("\n*----- " + "User List -------------------------------*");
        System.err.print(
                "\n1. Show all user data.\n2. with draw money .\n3.deposit money.\n4.Exit .\n Enter your choice : ");
        int choice = input.nextInt();
        switch (choice) {
            case 1:
                Showalluserdata(accountNum, usernam, addres, idNum, amoun, running, index);
                break;
            case 2:
                withdrawmoney(accountNum, usernam, addres, idNum, amoun, running, index);
                break;
            case 3:
                depositmoney(accountNum, usernam, addres, idNum, amoun, running, index);
                break;
            case 4:
                Mainlest(accountNum, usernam, addres, idNum, amoun, running, index);
                break;
        }
    }

    public static void Showalluserdata(int[] accountNum, String[] usernam, String[] addres, int[] idNum, double[] amoun,
            boolean[] running, int index) {
        Scanner input = new Scanner(System.in);

        System.err.println("\n*------------Show all userdata  --------------------------*");
        for (int i = 0; i < usernam.length; i++) {
            if (usernam[i] != null) {

                System.out.println(
                        "\n   username        : " + usernam[i]
                                + "\n   ID number       : " + idNum[i]
                                + "\n   Address         : " + addres[i]
                                + "\n   Amount of money : " + amoun[i] + "\n");

            } else if (usernam[i] == null) {
                continue;

            } else {
                System.err.println("There is no  !\n");
                break;
            }
        }
    }

    public static void withdrawmoney(int[] accountNum, String[] usernam, String[] addres, int[] idNum, double[] amoun,
            boolean[] running, int index) {
        Scanner input = new Scanner(System.in);

        System.err.println("\n*------------ withdraw money-------------------*");

        System.out.print("Enter The amount of money to be withdraw   : ");
        int Theamountofmoney = input.nextInt();
        boolean account_found = false;
        for (int i = 0; i < amoun.length; i++) {
            if (amoun[i] > Theamountofmoney) {
                amoun[i] = amoun[i] - Theamountofmoney;
                System.out.println("\n New Amount of money:" + amoun[i] + "\n");

                running[i] = false;
                account_found = true;

                System.err.println("\nSuccedd. . . .\n");
                break;
            }
        }
        if (!account_found) {
            System.err.println("\nError: This number not found.");
        }
        System.err.print("\n1. Try again\n2. Return to The User List\nEnter your choice : ");
        int choice = input.nextInt();
        if (choice == 1) {
            withdrawmoney(accountNum, usernam, addres, idNum, amoun, running, index);
        } else {
            UserList(accountNum, usernam, addres, idNum, amoun, running, index);
        }
    }

    public static void depositmoney(int[] accountNum, String[] usernam, String[] addres, int[] idNum, double[] amoun,
            boolean[] running, int index) {
        Scanner input = new Scanner(System.in);

        System.err.println("\n*------------ depositmoney-------------------*");

        System.out.print("Enter The amount of money to be depositmoney   : ");
        int Theamountofmoney = input.nextInt();
        boolean IDFound = false;
        for (int i = 0; i < amoun.length; i++) {
            if (Theamountofmoney >= 0) {
                amoun[i] = amoun[i] + Theamountofmoney;
                System.out.println("\n New Amonut of money:" + amoun[i] + "\n");

                running[i] = false;
                IDFound = true;

                System.err.println("\nSuccedd. . . .\n");
                break;
            }
        }
        if (!IDFound) {
            System.err.println("\nError: This number not found.");
        }
        System.err.print("\n1. Try again\n2. Return to The User List\nEnter your choice : ");
        int choice = input.nextInt();
        if (choice == 1) {
            depositmoney(accountNum, usernam, addres, idNum, amoun, running, index);
        } else {
            UserList(accountNum, usernam, addres, idNum, amoun, running, index);

        }
    }
}
