import java.io.*;
import java.util.Scanner;
public class Schedule {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		File AccountFile = new File("account.csv");
        File ScheduleFile = new File("schedule.csv");

        //FILE CREATION SA ACCOUNTS IF WALA PA
        if (!AccountFile.exists()) {
            try (FileWriter writer = new FileWriter(AccountFile)) {
                writer.write("Id,Role,Username,Password\n");
                System.out.println("Account.csv not found. Created a new CSV file.");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        //FILE CREATION SA SCHEDULES IF WALA PA
        if (!ScheduleFile.exists()) {
            try (FileWriter writer = new FileWriter(ScheduleFile)) {
                writer.write("Id,UserId,Title,Description,DueDate,Status\n");
                System.out.println("Schedule.csv not found. Created a new CSV file.");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        //INITIALIZATION OF GLOBAL VARIABLES
		String username = "";
		String pass = "";
		String newname = "";
		String newpass = "";

		
		boolean isusercorrect = false;
        boolean isuseradmin = false;
        boolean isloggedout = false;


        int menu = 0;
        int accopt = 0;
        int opt = 0;
        int accopt1 = 0;
		
		String[][] accounts = new String[0][4];
		String[][] accountsignedin = new String[1][4];

        //MAIN MENU FOR USER/ADMIN LOGIN AND REGISTER
        do{
            isloggedout = false;
            System.out.println("===== WELCOME TO SCHEDULE MANAGEMENT SYSTEM =====");
            do{
                //MAIN MENU
                System.out.println("[1] Register\n[2] Log in\n[3] Exit");
                System.out.print("Your option: ");
                opt = input.nextInt(); input.nextLine();
                System.out.println("");

                if(!((opt == 1) || (opt == 2) || (opt == 3))){
                    System.out.println("Invalid input. Please try again.\n");
                }
                //REGISTER ROUTE
                if(opt == 1){
                    int isadmin = 0;
                    String role = "";
                    boolean hasduplicate = false;
                    //ADMIN VERIFICATION
                    do{
                        System.out.print("Do you want to be admin? [1]Yes [2]No: ");
                        isadmin = input.nextInt(); input.nextLine();
                        System.out.println("");
                        if(!((isadmin == 1) || (isadmin == 2))){
                            System.out.println("Invalid input. Please try again.");
                            System.out.println("");
                        }else{
                        	if(isadmin == 1){
                        		role = "admin";
                        	}else if(isadmin == 2){
                        		role = "user";
                        	}
                        }
                    }while(!((isadmin == 1) || (isadmin == 2)));
                    //ADMIN ROUTE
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
                        String[][] temp = new String[csvtemp.length + 1][4];
                        int x = csvtemp.length;
                        int ide = x;
                        	temp[x][0] = Integer.toString(ide);
                        	temp[x][1] = role;
                            temp[x][2] = username;
                            temp[x][3] = pass;
                            accounts = temp;
						if(role.equals("admin")){
                        	System.out.println("Admin registered!\n");
						}else if(role.equals("user")){
							System.out.println("User registered!\n");
						}

                    //UPLAOD USERS TO CSV
                    try (FileWriter writer = new FileWriter(AccountFile, true)) {
                        int lastIndex = accounts.length - 1;
                        if (lastIndex >= 0) {
                                writer.write(accounts[lastIndex][0] + ","+accounts[lastIndex][1]+"," + accounts[lastIndex][2] + "," + accounts[lastIndex][3] + "\n");
                        }
                    } catch (IOException e) {
                        e.printStackTrace();
                    }

                //LOGIN ROUTE
                //CHECK KUNG NAA BA SA CSV AND NGALAN UG PASSWOERD
                }else if(opt == 2){
                    isusercorrect = false;
                    isuseradmin = false;
                    //RETREIVE CSV FILE TO ACCOUNTS
                    accounts = loadUserInformation(AccountFile);

                    System.out.print("Enter your username: ");
                    username = input.nextLine();
                    System.out.print("Enter your password: ");
                    pass = input.nextLine();
                    //USERNAME AND PASSWORD CHECK
                    for(int i = 0; i < accounts.length; i++){
                        if((accounts[i][2] != null) && (accounts[i][2].equals(username)) && 
                        (accounts[i][3] != null) && (accounts[i][3].equals(pass))){
                            isusercorrect = true;
                            if(accounts[i][1].equals("admin")){
                                isuseradmin = true;
                            }else if(accounts[i][1].equals("user")){
                                isuseradmin = false;
                            }

                            //ASSIGNING OF CURRENTLY LOGGED IN USER
                            if((isusercorrect == true) && (isloggedout == false)){
                                accountsignedin[0][0] = accounts[i][0];
                                accountsignedin[0][1] = accounts[i][1];
                                accountsignedin[0][2] = accounts[i][2];
                                accountsignedin[0][3] = accounts[i][3];
                            }
                            break;
                        }
                    }
                    if(isusercorrect == false){
                        System.out.println("Incorrect password or username. Please try again...\n");
                    }
                }else if(opt == 3){
                    System.out.println("Thank you for using this program...");
                    System.exit(0);
                }
            }while((!isusercorrect));
            //END OF USER/ADMIN REGISTRATION/LOG IN


            // MENU FOR USER SCHEDULES AND ADMIN SCHEDULE
            if(isuseradmin == true){
                System.out.println("Welcome admin\n");
            }else{
                System.out.println("Welcome user\n");
            }
            do{
	            System.out.println("===== SCHEDULE OPTIONS =====");
	            System.out.println("[1] Create Schedule");
	            System.out.println("[2] View Schedule");
	            System.out.println("[3] Update Schedule");
	            System.out.println("[4] Delete Schedule");
	            System.out.println("[5] Account managment");
	            System.out.println("[6] Log Out");
	            System.out.print("Enter Choice: ");
	            menu = input.nextInt(); input.nextLine();
	            System.out.println("");
	            
		            if(menu == 1){
                        System.out.println("===== TASK CREATION =====");
			            }else if(menu == 5){
			            	do{
				            	System.out.println("===== ACCOUNT MANAGEMENT =====");
				            	System.out.println("[1] Update Username");
				            	System.out.println("[2] Update Password");
                                System.out.println("[3] Delete Account");
				            	System.out.println("[4] Back to Menu");
				            	System.out.print("Enter Choice: ");
				            	accopt = input.nextInt(); input.nextLine();
				            	System.out.println("");
				            	
				            	// USERNAME UPDATE
				            	if(accopt == 1){
				            		System.out.print("Enter New Username:");
				            		newname = input.nextLine();
				            		
					            		System.out.println("Are you sure you want to replace "+ accountsignedin[0][2]+" with "+newname+"?");
					            		System.out.println("[1] Yes");
						            	System.out.println("[2] No");
						            	System.out.print("Enter Choice: ");
					            		accopt1 = input.nextInt(); input.nextLine();
					            		System.out.println("");
				            		if(accopt1 == 1){
				            			accountsignedin[0][2] = newname;
                                        accountsignedin = updateuserinfo(AccountFile, accountsignedin);
                                        System.out.println("Username updated!");
                                        System.out.println("");
				            		}
                                    // PASSWORD UPDATE
				            	}else if(accopt == 2){
                                    System.out.print("Enter New Password:");
				            		newpass = input.nextLine();
				            		
					            		System.out.println("Are you sure you want to replace "+ accountsignedin[0][3]+" with "+newpass+"?");
					            		System.out.println("[1] Yes");
						            	System.out.println("[2] No");
						            	System.out.print("Enter Choice: ");
					            		accopt1 = input.nextInt(); input.nextLine();
					            		System.out.println("");
				            		if(accopt1 == 1){
				            			accountsignedin[0][3] = newpass;
                                        accountsignedin = updateuserinfo(AccountFile, accountsignedin);
                                        System.out.println("Password updated!");
                                        System.out.println("");
				            		}
                                    //DELETE ACCOUNT
				            	}else if (accopt == 3) { 
                                    System.out.println("Are you sure you want to permanently delete account " + accountsignedin[0][2] + "?");
                                    System.out.println("[1] Yes");
                                    System.out.println("[2] No");
                                    System.out.print("Enter Choice: ");
                                    accopt1 = input.nextInt(); input.nextLine();
                                    System.out.println("");

                                    if (accopt1 == 1) {
                                        boolean removed = deleteAccountFromCsv(AccountFile, accountsignedin[0][0]);
                                        if (removed) {
                                            System.out.println("Account deleted.\n");
                                            accountsignedin[0][0] = null;
                                            accountsignedin[0][1] = null;
                                            accountsignedin[0][2] = null;
                                            accountsignedin[0][3] = null;
                                            isloggedout = true;
                                            isusercorrect = false;
                                            isuseradmin = false;
                                            menu = 6; // exit maon ni ang mo exit padung sa register
                                            break;  
                                        } else {
                                            System.out.println("Account could not be deleted.\n");
                                        }
                                    }
                                }else{
                                        System.out.println("Invalid input. Please try again.");
                                        System.out.println("");
                                    }	            	
			            	}while(((accopt != 4) || (accopt1 != 2)));
		            }else if(menu == 6){
		            	isloggedout = true;
                        isusercorrect = false;
                        isuseradmin = false;
                        accountsignedin[0][0] = null;
                        accountsignedin[0][1] = null;
                        accountsignedin[0][2] = null;
                        accountsignedin[0][3] = null;
                        System.out.println("Successfully logged out.\n");
		            }
	            
	            //KAYO NA BAHALA SA PAG DESIGN BASTA WAG LANG FEED SA AI DAHIL I CHANGE NIYA ANG CODE
            }while(menu != 6);
	        }while(menu == 6);

        //METHOOOODDDSSSSS pababa
	}
    //CHECK DUPLICATES SA CSV GAMIT USERNAME
        static String[] loadCsvUsernames(File AccountFile) {
        int existingCount = 0;

        //TIG IHAP PILA USERS SA CSV
        if (AccountFile.exists()) {
            try (Scanner input = new Scanner(AccountFile)) {
                while (input.hasNextLine()) {
                    String line = input.nextLine().trim();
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
            try (Scanner input = new Scanner(AccountFile)) {
                while (input.hasNextLine()) {
                    String line = input.nextLine().trim();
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
    static String[][] loadUserInformation(File AccountFile) {
        int existingCount = 0;

        //TIG IHAP PILA USERS SA CSV
        if (AccountFile.exists()) {
            try (Scanner input = new Scanner(AccountFile)) {
                if (input.hasNextLine()) {
                    input.nextLine(); 
                }
                while (input.hasNextLine()) {
                    String line = input.nextLine().trim();
                    if (!line.isEmpty()) {
                            existingCount++;
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        String[][] csvtemp = new String[existingCount][4];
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
                        /*if(parts[1].equals("0")){*/
                            csvtemp[csvSize][0] = parts[0].trim(); 
                            csvtemp[csvSize][1] = parts[1].trim();
                            csvtemp[csvSize][2] = parts[2].trim();
                            csvtemp[csvSize][3] = parts[3].trim();
                            csvSize++;
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        return csvtemp;
    }
    //METHOD FOR UPDATING USER INFORMATION
    static String[][] updateuserinfo(File AccountFile, String[][] temparray) {
        String id = temparray[0][0].trim();
        String newname = temparray[0][2].trim();
        String newpass = temparray[0][3].trim();
        int existingCount = 0;
        int index = 0;

        //TIG IHAP PILAY USER SA CSV including header
        try (Scanner input = new Scanner(AccountFile)) {
            while (input.hasNextLine()) {
                if (!input.nextLine().trim().isEmpty()) {
                    existingCount++;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            return temparray;
        }

        String[] lines = new String[existingCount];
        boolean updated = false;

        //RETREIVE AND CHANGE SOME PARTS SA USER INFO
        try (Scanner input = new Scanner(AccountFile)) {
            while (input.hasNextLine()) {
                String line = input.nextLine().trim();
                if (line.isEmpty()) {
                    continue;
                }

                String[] parts = line.split(",");
                if (!updated && parts.length == 4 && parts[0].trim().equals(id)) {
                    parts[2] = newname;
                    parts[3] = newpass;
                    line = parts[0].trim() + "," + parts[1].trim() + ","
                            + parts[2].trim() + "," + parts[3].trim();
                    updated = true; // update only the first matching ID row
                }

                lines[index++] = line;
            }
        } catch (IOException e) {
            e.printStackTrace();
            return temparray;
        }
        //OVERWRITE AND UPDATED USER INFO PADUNG SA CSV
        try (FileWriter writer = new FileWriter(AccountFile, false)) {
            for (int i = 0; i < index; i++) {
                writer.write(lines[i] + "\n");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return temparray;
    }
    //METHOD PARA SA PAG DELETE UG ACCOUNT
    static boolean deleteAccountFromCsv(File AccountFile, String targetId) {

        String idToDelete = targetId.trim();
        int existingCount = 0;

        //TIG IHAP PILAY USER (including header)
        try (Scanner sc = new Scanner(AccountFile)) {
            while (sc.hasNextLine()) {
                if (!sc.nextLine().trim().isEmpty()) {
                    existingCount++;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }

        String[] lines = new String[existingCount];
        int Index = 0;
        boolean deleted = false;

        //COPY EVERYLINE EXCEPT SA KATUNG USER NA I DELETE ae ang signedin
        try (Scanner sc = new Scanner(AccountFile)) {
            while (sc.hasNextLine()) {
                String line = sc.nextLine().trim();
                if (line.isEmpty()) {
                    continue;
                }

                //remove a line
                String[] parts = line.split(",");
                if (parts.length == 4 && parts[0].trim().equals(idToDelete)) {
                    deleted = true;
                    continue; 
                }

                lines[Index++] = line;
            }
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }

        if (deleted == false) {
            return false;
        }

        //OVERWRITE THE CSV PERO WALA NATUNG DELETED
        try (FileWriter writer = new FileWriter(AccountFile, false)) {
            for (int i = 0; i < Index; i++) {
                writer.write(lines[i] + "\n");
            }
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }

        return true;
    }
}