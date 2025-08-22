package com.hibernate.actor_movie;

import java.util.Scanner;

import com.hibernate.actor_movie.dao.ActorDao;

public class App_switchCase {
    public static void main(String[] args) {
        ActorDao adao = new ActorDao();
        Scanner sc = new Scanner(System.in);
        int choice = -1;

        while (true) {
            System.out.println("\n======= Actor Management Menu =======");
            System.out.println("1. Add Actor");
            System.out.println("2. Find Actor By ID");
            System.out.println("3. Find Actor By First Name");
            System.out.println("4. Find Actor By Last Name");
            System.out.println("5. Find Actor Between Age");
            System.out.println("6. Find Actor By Industry");
            System.out.println("7. Find Actor By Nationality");
            System.out.println("8. Update Actor Age By ID");
            System.out.println("9. Update Actor Nationality By First Name");
            System.out.println("10. Update Actor Salary By Industry");
            System.out.println("11. Delete Actor By ID");
            System.out.println("12. Exit");
            System.out.print("Enter your choice: ");

            try {
                if (sc.hasNextInt()) {
                    choice = sc.nextInt();
                    sc.nextLine(); // consume newline

                    switch (choice) {
                        case 1:
                            adao.addActor();
                            break;
                        case 2:
                            adao.findActorById();
                            break;
                        case 3:
                            adao.findActorByFirstName();
                            break;
                        case 4:
                            adao.findActorByLastName();
                            break;
                        case 5:
                            adao.findActorBetweenAge();
                            break;
                        case 6:
                            adao.findActorByIndustry();
                            break;
                        case 7:
                            adao.findActorByNationality();
                            break;
                        case 8:
                            adao.updateActorByAgeById();
                            break;
                        case 9:
                            adao.updateActorNationalityByFirstName();
                            break;
                        case 10:
                            adao.updateActorSalayByIndustry();
                            break;
                        case 11:
                            adao.deletectorById();
                            break;
                        case 12:
                            System.out.println("Exiting the program. Goodbye!");
                            sc.close();
                            return;
                        default:
                            System.out.println("⚠ Invalid choice. Please select a valid option (1–12).");
                    }
                } else {
                    System.out.println("❌ Invalid input. Please enter a number between 1 and 12.");
                    sc.nextLine(); // consume the invalid input
                }
            } catch (Exception e) {
                System.out.println("❌ Error occurred: " + e.getMessage());
                sc.nextLine(); // clear buffer
            }
        }
    }
}
