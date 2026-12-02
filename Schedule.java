import java.io.*;
import java.util.Scanner;
public class Schedule {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		File AccountFile = new File("account.csv");

        //FILE CREATION IF WALA PA
        if (!AccountFile.exists()) {
            try (FileWriter writer = new FileWriter(AccountFile)) {
                writer.write("Id,Role,Username,Password\n");
                System.out.println("Account.csv not found. Created a new CSV file.");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        //INITIALIZATION OF GLOBAL VARIABLES
		int opt = 0;
		String username = "";
		String pass = "";
		boolean isusercorrect = false;
        boolean isuseradmin = false;
        int mainmenu = 0;
		
		String[][][] accounts = new String[0][2][2];

        //MAIN MENU FOR USER/ADMIN LOGIN AND REGISTER
        do{
            System.out.println("===== WELCOME TO SCHEDULE MANAGEMENT SYSTEM =====");
            do{
                //MAIN MENU
                System.out.println("\n[1] Register\n[2] Sign in\n[3] Exit");
                System.out.print("Your option: ");
                opt = input.nextInt(); input.nextLine();

                if(!((opt == 1) || (opt == 2) || (opt == 3))){
                    System.out.println("Invalid input. Please try again.");
                }
                //REGISTER ROUTE
                if(opt == 1){
                    int isadmin = 0;
                    boolean hasduplicate = false;
                    //ADMIN VERIFICATION
                    do{
                        System.out.print("\nDo you want to be admin? [1]Yes [2]No: ");
                        isadmin = input.nextInt(); input.nextLine();
                        if(!((isadmin == 1) || (isadmin == 2))){
                            System.out.println("Invalid input. Please try again.");
                        }
                    }while(!((isadmin == 1) || (isadmin == 2)));
                    //ADMIN ROUTE
                    if(isadmin == 1){
                        do {
                            hasduplicate = false; 
                            
                            System.out.print("Enter your username: ");
                            username = input.nextLine();
                            System.out.print("Enter your password: ");
                            pass = input.nextLine();
                            //DUPLICATE USERNAME CHECK

                            String[] csvtemp = loadCsvUsernames(AccountFile);
                            
                            for (int i = 0; i < csvtemp.length; i++) {
                                    String usercheck = csvtemp[i]; 
                                    
                                    if (usercheck != null && usercheck.equals(username)) {
                                        hasduplicate = true;
                                        System.out.println("Username already taken, Please try a different one.\n");
                                        break;
                                }
                                if (hasduplicate) {
                                    break; 
                                }
                            }

                        } while (hasduplicate);
                        //ADMIN ADD TO THE ACCUNT ARRAY

                        String[] csvtemp = loadCsvUsernames(AccountFile);
                        String[][][] temp = new String[csvtemp.length +1][2][2];
                        int x = csvtemp.length;
                            temp[x][0][0] = username;
                            temp[x][0][1] = pass;
                            accounts = temp;

                            System.out.println("Admin registered!");
                    //USER ROUTE
                    }else if(isadmin == 2){
                        do {
                            hasduplicate = false; 
                            
                            System.out.print("Enter your username: ");
                            username = input.nextLine();
                            System.out.print("Enter your password: ");
                            pass = input.nextLine();
                            //DUPLICATE CHECKER

                            String[] csvtemp = loadCsvUsernames(AccountFile);
                            
                            for (int i = 0; i < csvtemp.length; i++) {
                                    String usercheck = csvtemp[i]; 
                                    
                                    if (usercheck != null && usercheck.equals(username)) {
                                        hasduplicate = true;
                                        System.out.println("Username already taken, Please try a different one.\n");
                                        break;
                                }
                                if (hasduplicate) {
                                    break; 
                                }
                            }

                        } while (hasduplicate);
                        //ADD USER TO THE ACCUNTS ARRAY
                        String[] csvtemp = loadCsvUsernames(AccountFile);
                        String[][][] temp = new String[csvtemp.length +1][2][2];
                        int x = csvtemp.length;
                            temp[x][1][0] = username;
                            temp[x][1][1] = pass;
                            accounts = temp;

                            System.out.println("User registered!");
                    }

                    //UPLAOD USERS TO CSV
                    try (FileWriter writer = new FileWriter(AccountFile, true)) {
                        int lastIndex = accounts.length - 1;
                        if (lastIndex >= 0) {
                            if (accounts[lastIndex][0][0] != null) {
                                writer.write(lastIndex + ","+0+"," + accounts[lastIndex][0][0] + "," + accounts[lastIndex][0][1] + "\n");
                            } else if (accounts[lastIndex][1][0] != null) {
                                writer.write(lastIndex + ","+1+"," + accounts[lastIndex][1][0] + "," + accounts[lastIndex][1][1] + "\n");
                            }
                        }
                    } catch (IOException e) {
                        e.printStackTrace();
                    }

                //LOGIN ROUTE
                //CHECK KUNG NAA BA SA CSV AND NGALAN UG PASSWOERD
                }else if(opt == 2){
                    //RETREIVE CSV FILE TO ACCOUNTS
                    accounts = loadUserInformation(AccountFile);

                    System.out.print("Enter your username: ");
                    username = input.nextLine();
                    System.out.print("Enter your password: ");
                    pass = input.nextLine();
                    //USERNAME AND PASSWORD CHECK
                    for(int i = 0; i < accounts.length; i++){
                        if((accounts[i][0][0] != null) && (accounts[i][0][0].equals(username)) && 
                        (accounts[i][0][1] != null) && (accounts[i][0][1].equals(pass))){
                            isusercorrect = true;
                            isuseradmin = true;
                        }
                        if((accounts[i][1][0] != null) && (accounts[i][1][0].equals(username)) && 
                        (accounts[i][1][1] != null) && (accounts[i][1][1].equals(pass))){
                            isusercorrect = true;
                        }
                    }

                    if(isusercorrect == false){
                        System.out.println("Incorrect password or username. Please try again...");
                    }
                }else if(opt == 3){
                    System.out.println("Thank you for using this program...");
                    System.exit(0);
                }
            }while((!isusercorrect));
            //END OF USER/ADMIN REGISTRATION/LOG IN


            // MENU FOR USER SCHEDULES AND ADMIN SCHEDULE
            if(isuseradmin == true){
                System.out.println("Welcome admin");
            }else{
                System.out.println("Welcome user");
            }
            System.out.println("\n===== SCHEDULE OPTIONS =====");
            System.out.println("\nWill is come");
            System.out.println("[1] Main Menu");
            System.out.println("[2] View Schedules");
            System.out.println("[3] Main Menu");
            System.out.println("[5] Main Menu");
            System.out.println("Enter choice");
            mainmenu = input.nextInt(); input.nextLine();
            //KAYO NA BAHALA SA PAG DESIGN BASTA WAG LANG FEED SA AI DAHIL I CHANGE NIYA ANG CODE

        }while(mainmenu == 5);




        //METHOOOODDDSSSSS pababa
	}
    //CHECK DUPLICATES SA CSV GAMIT USERNAME
        static String[] loadCsvUsernames(File AccountFile) {
        int existingCount = 0;

        //TIG IHAP PILA USERS SA CSV
        if (AccountFile.exists()) {
            try (Scanner sc = new Scanner(AccountFile)) {
                while (sc.hasNextLine()) {
                    String line = sc.nextLine().trim();
                    if (!line.isEmpty()) {
                            existingCount++;
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        String[] csvtemp = new String[existingCount];
        int csvSize = 0;

        //TEMPORARY ARRAY PARA SA USERNAMES pang chick
        if (AccountFile.exists()) {
            try (Scanner sc = new Scanner(AccountFile)) {
                while (sc.hasNextLine()) {
                    String line = sc.nextLine().trim();
                    if (!line.isEmpty()) {
                        String[] parts = line.split(",");
                            csvtemp[csvSize] = parts[2].trim(); 
                            csvSize++;
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        return csvtemp;
    }


    
    //PANG RETREIVE SA USER SA CSV
    static String[][][] loadUserInformation(File AccountFile) {
        int existingCount = 0;

        //TIG IHAP PILA USERS SA CSV
        if (AccountFile.exists()) {
            try (Scanner sc = new Scanner(AccountFile)) {
                if (sc.hasNextLine()) {
                    sc.nextLine(); 
                }
                while (sc.hasNextLine()) {
                    String line = sc.nextLine().trim();
                    if (!line.isEmpty()) {
                            existingCount++;
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        String[][][] csvtemp = new String[existingCount][2][2];
        int csvSize = 0;

        //TEMPORARY ARRAY PARA SA INFORMATION SA USER 
        if (AccountFile.exists()) {
            try (Scanner sc = new Scanner(AccountFile)) {
                if (sc.hasNextLine()) {
                    sc.nextLine(); 
                }
                while (sc.hasNextLine()) {
                    String line = sc.nextLine().trim();
                    if (!line.isEmpty()) {
                        String[] parts = line.split(",");
                        if(parts[1].equals("0")){
                            csvtemp[csvSize][0][0] = parts[2].trim(); 
                            csvtemp[csvSize][0][1] = parts[3].trim();
                            csvSize++;
                        }else if(parts[1].equals("1")){
                            csvtemp[csvSize][1][0] = parts[2].trim(); 
                            csvtemp[csvSize][1][1] = parts[3].trim();
                            csvSize++;
                        }
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        return csvtemp;
    }
}