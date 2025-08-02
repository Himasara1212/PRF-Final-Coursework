import java.util.*;

public class PigeonService {
    static Scanner input = new Scanner(System.in);
    static String username = "danujav";
    static String password = "1234";

    //SUPPLERS ARRAY
    static String[][] suppliers = new String[0][2];

    // CATEGORY ARRAY
    static String[][] categories = new String[0][2];

    //ITEM ARRAY
    static String[][] items = new String[0][6];




    public static void main(String[] args) {
        loginPage();
    }

    public static void loginPage() {
        System.out.println("+----------------------------------------------------------------+");
        System.out.println("|                       LOGIN PAGE                                |");
        System.out.println("+----------------------------------------------------------------+\n");

        String name = "";
        while (!username.equals(name)) {
            System.out.print("User Name : ");
            name = input.nextLine();
            if (!name.equals(username)) {
                System.out.println("User name is incorrect. Please try again!\n");
            }
        }

        String pw = "";
        while (!password.equals(pw)) {
            System.out.print("Password : ");
            pw = input.nextLine();
            if (!pw.equals(password)) {
                System.out.println("Password is invalid. Please try again!\n");
            }
        }

        clearConsole();
        homePage();
    }

    public static void homePage() {
        System.out.println("+----------------------------------------------------------------+");
        System.out.println("|              WELCOME TO IJSE STOCK MANAGEMENT SYSTEM 	        |");
        System.out.println("+----------------------------------------------------------------+\n");

        System.out.println("[1] Change the Credentials\t\t[2] Supplier Manage\n[3] Stock Manage\t\t\t[4] Log out\n[5] Exit the system\n");

        System.out.print("Enter an option to continue > ");
        char option = input.next().charAt(0);
        input.nextLine();

        clearConsole();

        switch (option) {
            case '1' -> changetheCredentials();
            case '2' -> supplierManage();
            case '3' -> stockManagement();
            case '4' -> loginPage();
            case '5' -> System.exit(0);
            default -> {
                System.out.println("Invalid option. Please select again.\n");
                homePage();
            }
        }
    }

    public static void changetheCredentials() {
        System.out.println("+---------------------------------------------------------------+");
        System.out.println("|                 CREDENTIAL MANAGE                              |");
        System.out.println("+---------------------------------------------------------------+");

        System.out.print("Please enter the user name to verify it's you: ");
        String enteredUsername = input.next();

        if (!enteredUsername.equals(username)) {
            System.out.println("Invalid user name. Try again!");
            return;
        }else{
            System.out.println("Hey danujav");
        }

        System.out.print("Enter your current password: ");
        String enteredPw = input.next();

        if (!enteredPw.equals(password)) {
            System.out.println("Incorrect password. try again!");
            return;
        }

        System.out.print("Enter your new password: ");
        String newPw = input.next();
        password = newPw;

        System.out.print("Password changed successfully! Do you want to go to home page (Y/N): ");
        char home = input.next().charAt(0);

        clearConsole();
        if (home == 'y' || home == 'Y') {
            homePage();
        } else {
            loginPage();
        }
    }

    public static void supplierManage() {
        System.out.println("+----------------------------------------------------------------+");
        System.out.println("|                         SUPPLIER MANAGE                        |");
        System.out.println("+----------------------------------------------------------------+");

        System.out.println("[1] Add Supplier\t\t[2] View Supplier");
        System.out.println("[3] Update Supplier\t\t[4] Delete Supplier");
        System.out.println("[5] Search Supplier\t\t[6] Back to Home");

        System.out.print("Enter an option to continue > ");
        char option = input.next().charAt(0);
        input.nextLine();

        clearConsole();

        switch (option) {
            case '1' -> addSupplier();
            case '2' -> viewSuppliers();
            case '3' -> updateSuppliers();
            case '4' -> deleteSuppliers();
            case '5' -> searchSuppliers();
            case '6' -> homePage();
            default -> {
                System.out.println("Invalid option. Please select again.\n");
                supplierManage();
            }
        }
    }

    public static void addSupplier() {
        System.out.println("+----------------------------------------------------------------+");
        System.out.println("|                          ADD SUPPLIER                         |");
        System.out.println("+----------------------------------------------------------------+");

        System.out.print("Supplier ID    : ");
        String id = input.nextLine().trim();

        // Check if ID already exists
        for (int i = 0; i < suppliers.length; i++) {
            if (suppliers[i][0].equals(id)) {
                System.out.println("Supplier ID already exists. Try another.");
                return;
            }
        }

        System.out.print("Supplier Name  : ");
        String name = input.nextLine();


        //NEED TO GROW THE ARRAY
        suppliers = growArray(suppliers);

        //AFTER GROW THE ARRAY INSERT VALUES IN TO THIS ARRAY last index
        suppliers[suppliers.length-1][0] = id;
        suppliers[suppliers.length-1][1] = name;

        System.out.println("Supplier added successfully!");

        System.out.print("Do you want to add another supplier? (Y/N): ");
        char another = input.next().charAt(0);
        input.nextLine();

        clearConsole();
        if (another == 'Y' || another == 'y') {
            addSupplier();
        } else {
            supplierManage();
        }
    }

    private static String[][] growArray(String[][] array) {
        String[][] temp = new String[array.length+1][2];

        for(int i = 0; i < array.length; i++) {
            temp[i] =  array[i];
        }

        return temp;
    }

    public static void updateSuppliers() {
        System.out.println("+----------------------------------------------------------------+");
        System.out.println("|						 UPDATE SUPPLIER 						 |");
        System.out.println("+----------------------------------------------------------------+");
        System.out.print("Supplier ID : ");
        String id = input.nextLine();

        boolean found = false;
        for (int i = 0; i < suppliers.length; i++) {
            if (suppliers[i][0].equals(id)) {
                System.out.print("Enter the new supplier name: ");
                suppliers[i][1] = input.nextLine();
                System.out.println("Updated successfully! \n");
                found = true;

                viewSuppliers();
                break;
            }
        }

        if (!found) {
            System.out.println("Can't find supplier id. try again!");
        }

        System.out.print("Do you want to update another supplier? (Y/N): ");
        if (input.next().equalsIgnoreCase("Y")) {
            input.nextLine();
            clearConsole();
            updateSuppliers();
        } else {
            input.nextLine();
            clearConsole();
            supplierManage();
        }
    }

    public static void deleteSuppliers() {
        System.out.println("+----------------------------------------------------------------+");
        System.out.println("|						DELETE SUPPLIER 		   				|");
        System.out.println("+----------------------------------------------------------------+");
        System.out.print("Supplier ID : ");
        String id = input.nextLine();

        boolean found = false;

        for (int i = 0; i < suppliers.length; i++) {
            if(id.equals(suppliers[i][0])) {
                suppliers = deleteFromArray(suppliers, id);
                System.out.println("Supplier deleted successfully! \n");
                viewSuppliers();
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Supplier Id Not Found!!");
        }

        System.out.print("Do you want to delete another supplier? (Y/N): ");
        if (input.next().equalsIgnoreCase("Y")) {
            input.nextLine();
            clearConsole();
            deleteSuppliers();
        } else {
            input.nextLine();
            clearConsole();
            supplierManage();
        }
    }

    private static String[][] deleteFromArray(String[][] suppliers, String id) {
        String[][] temp = new String[suppliers.length-1][2];  //HERE DECREES THE LENGTH IN ARRAY -1

        int j = 0;
        for(int i = 0; i < suppliers.length; i++) {
            if(!id.equals(suppliers[i][0])) {
                //IF NOT EQUALS THERE COPY PREVIOUS DATA ON THE ARRAY
                temp[j] = suppliers[i];
                j++;
            }
        }

        return temp;
    }

    public static void viewSuppliers() {
        System.out.println("+----------------------------------------------------------------+");
        System.out.println("|                         VIEW SUPPLIERS                         |");
        System.out.println("+----------------------------------------------------------------+");

        if (suppliers.length == 0) {
            System.out.println("No suppliers found.\n");
        } else {
            // Print headings
            System.out.printf("%-15s %-20s\n", "SUPPLIER ID", "SUPPLIER NAME");
            System.out.println("--------------------------------------------------------------");

            // Print each supplier
            for (int i = 0; i < suppliers.length; i++) {
                System.out.printf("%-15s %-20s\n", suppliers[i][0], suppliers[i][1]);
            }
        }

        System.out.print("\nDo you want to go to supplier manage page (Y/N): ");
        if (input.next().equalsIgnoreCase("Y")) {
            input.nextLine();
            clearConsole();
            supplierManage();
        } else {
            input.nextLine();
            clearConsole();
            homePage();
        }
    }

    public static void searchSuppliers() {
        System.out.println("+----------------------------------------------------------------+");
        System.out.println("|						 SEARCH SUPPLIER 						 |");
        System.out.println("+----------------------------------------------------------------+");
        System.out.print("Supplier ID: ");
        String id = input.nextLine();

        boolean found = false;
        for (int i = 0; i < suppliers.length; i++) {
            if (suppliers[i][0].equals(id)) {
                System.out.println("Supplier ID   : " + suppliers[i][0]);
                System.out.println("Supplier Name : " + suppliers[i][1]);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.print("can't find supplier id. try again!");
        }

        System.out.print("added successfully! Do you want to added another find(Y/N)? ");
        if (input.next().equalsIgnoreCase("Y")) {
            input.nextLine();
            clearConsole();
            searchSuppliers();
        } else {
            input.nextLine();
            clearConsole();
            supplierManage();
            homePage();
        }
    }



    public static void stockManagement() {
        System.out.println("+---------------------------------------------------------------+");
        System.out.println("|              			STOCK MANAGEMENT 			 	        |");
        System.out.println("+---------------------------------------------------------------+\n");

        System.out.println("[1] Manage Item categories\t\t[2] Add Item");
        System.out.println("[3] Get Items Supplier Wise\t\t[4] View Item");
        System.out.println("[5] Rank Item Per Unit Price\t\t [6] Home Page\n");

        System.out.print("Enter an option to continue > ");
        char option = input.next().charAt(0);
        input.nextLine();

        clearConsole();

        switch (option) {
            case '1' -> manageItemCategories();
            case '2' -> addItem();
            case '3' -> getItemsSupplierWise();
            case '4' -> {
                viewAllItems();
                System.out.println("\nPress Enter to return to Stock Management...");
                input.nextLine(); // Wait for Enter
                clearConsole();
                stockManagement(); // Go back to stock menu
            }
            case '5' -> rankItemsPerUnitPrice();
            case '6' -> homePage();
            default -> {
                System.out.println("Invalid option. Please select again.\n");
                homePage();
            }
        }
    }

    public static void manageItemCategories() {
        System.out.println("+---------------------------------------------------------------+");
        System.out.println("|              	    MANAGE ITEM CATEGORY 			 	        |");
        System.out.println("+---------------------------------------------------------------+\n");

        System.out.println("[1] Add New Item Category\t\t[2] View All Item Categories");
        System.out.println("[3] Update Item Category\t\t[4] Delete Item Category");
        System.out.println("[5] Stock Management");

        System.out.print("Enter an option to continue > ");
        char option = input.next().charAt(0);
        input.nextLine();
        clearConsole();

        switch (option) {
            case '1' -> addNewItemCategory();
            case '2' -> {
                viewAllCategories();
                System.out.println("\nPress Enter to return to Item Category Management...");
                input.nextLine(); // Wait for Enter
                clearConsole();
                manageItemCategories(); // Go back to stock menu
            }
            case '3' -> updateItemCategory();
            case '4' -> deleteItemCategory();
            case '5' -> stockManagement();
            default -> {
                System.out.println("Invalid option. Please select again.\n");
                homePage();
            }
        }
    }

    private static void viewAllCategories() {
        System.out.println("----------------------------------------------------");
        System.out.println("\t\tView All Item Categories");
        System.out.println("----------------------------------------------------");

        if (categories == null || categories.length == 0) {
            System.out.println("No categories found.\n");
            return;
        }

        System.out.printf("%-15s %-20s%n", "Category ID", "Category Name");
        System.out.println("------------------------------------------");

        for (String[] category : categories) {
            System.out.printf("%-15s %-20s%n", category[0], category[1]);
        }
    }

    public static void addNewItemCategory() {
        while (true) {
            System.out.println("+---------------------------------------------------------------+");
            System.out.println("|              	    ADD ITEM CATEGORY 			 	        |");
            System.out.println("+---------------------------------------------------------------+\n");

            //INPUT THE CATEGORY ID
            System.out.print("Enter the item category id: ");
            String newCategoryId = input.nextLine();

            for (int i = 0; i < categories.length; i++) {
                if (categories[i][0].equals(newCategoryId)) {
                    System.out.println("Category Id is already exists!");
                    return;
                }
            }


            //INPUT THE CATEGORY NAME
            System.out.print("Enter the new item category: ");
            String newCategory = input.nextLine();

            for (int i = 0; i < categories.length; i++) {
                if (categories[i][1].equals(newCategory)) {
                    System.out.println("Category already exists!");
                    return;
                }
            }

            categories = growCategoryArray(categories);
            categories[categories.length-1][0] = newCategoryId;
            categories[categories.length-1][1] = newCategory;
            System.out.print("added successfully!");

            System.out.println("Do you want to add another category (Y/N)? ");
            String choice = input.nextLine();
            if(choice.equals("n") || choice.equals("N")) {
                clearConsole();
                manageItemCategories();
            }
        }
    }

    private static String[][] growCategoryArray(String[][] categories) {
        String[][] temp = new String[categories.length+1][2];

        for(int i = 0; i < categories.length; i++){
            temp[i] = categories[i];
        }

        return temp;
    }

    public static void deleteItemCategory() {
        while (true) {
            System.out.println("+---------------------------------------------------------------+");
            System.out.println("|                   DELETE ITEM CATEGORY                        |");
            System.out.println("+---------------------------------------------------------------+\n");

            System.out.print("Enter the category id to delete: ");
            String categoryToDelete = input.nextLine();

            boolean found = false;
            for (int i = 0; i < categories.length; i++) {
                if (categories[i][0].equals(categoryToDelete)) {
                    //HERE FOUND THE CATEGORY
                    //NEED TO DELETE HERE
                    categories = deleteCategory(categories, categoryToDelete);
                    System.out.println("deleted successfully! \n");
                    viewAllCategories();
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("can't find category. try again!");
            }

            System.out.print("Do you want to delete another category? (Y/N): ");
            String choice = input.nextLine().trim();

            if(choice.equals("n") || choice.equals("N")) {
                clearConsole();
                stockManagement();
            }
        }
    }

    private static String[][] deleteCategory(String[][] categories, String categoryToDelete) {
        String[][] temp = new String[categories.length-1][2]; //HERE REDUCE THE ARRAY LENGTH -1

        //HERE NEED TO COPY THE PREVIOUS VALES
        int j = 0;
        for (int i = 0; i < categories.length; i++) {
            if(!categoryToDelete.equals(categories[i][0])) {
                temp[j] = categories[i];
                j++;
            }
        }

        return temp;
    }

    public static void updateItemCategory() {
        while (true) {
            System.out.println("+---------------------------------------------------------------+");
            System.out.println("|                      UPDATE ITEM CATEGORY                      |");
            System.out.println("+---------------------------------------------------------------+\n");

            System.out.print("Enter the category id to update: ");
            String oldCategory = input.nextLine();

            boolean found = false;
            for (int i = 0; i < categories.length; i++) {
                if (categories[i][0].equals(oldCategory)) {
                    //CATEGORY IS FOUND
                    System.out.print("Enter the new category name: ");
                    String newCategory = input.nextLine();

                    categories[i][1] = newCategory;
                    System.out.println("Category updated successfully!\n");
                    viewAllCategories();

                    for (int j = 0; j < categories.length; j++) {
                        if (categories[j].equals(newCategory)) {
                            System.out.println("This new category already exists. Update cancelled.");
                            return;
                        }
                    }

                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Category not found.");
            }

            System.out.print("Do you want to update another category? (Y/N): ");
            String choice = input.nextLine();
            if(choice.equals("n") || choice.equals("N")) {
                clearConsole();
                stockManagement();
            }
        }
    }

    public static void addItem() {
        System.out.println("+---------------------------------------------------------------+");
        System.out.println("|                            ADD ITEM                           |");
        System.out.println("+---------------------------------------------------------------+");

        if(isOkSupplersAndCategories()){
            System.out.print("Enter the Item Code : ");
            String itemCode = input.nextLine();

            //HERE CAN VIEW SUPPLIERS
            allSuppliers();
            System.out.print("Enter Supplier ID: ");
            String supplierId = input.nextLine();

            //HERE WE CAN VIEW CATEGORY
            viewAllCategories();
            System.out.print("Enter Category ID: ");
            String categoryId = input.nextLine();

            System.out.print("Description : ");
            String description = input.nextLine();

            System.out.print("Unit Price : ");
            double unitPrice = input.nextDouble();

            System.out.print("Quantity : ");
            int quantity = input.nextInt();


            items = growItemArray(items);
            items[items.length-1][0] = itemCode;
            items[items.length-1][1] = supplierId;
            items[items.length-1][2] = categoryId;
            items[items.length-1][3] = description;
            items[items.length-1][4] = Double.toString(unitPrice);
            items[items.length-1][5] = Integer.toString(quantity);
            System.out.println("Items added successfully!\n");

            System.out.print("\nDo you want to add Another Item ? (Y/N) : ");
            String choice = input.next();
            if(choice.equals("n") || choice.equals("N")) {
                clearConsole();
                stockManagement();
            }else{
                clearConsole();
                addItem();
            }
        }

    }

    private static void allSuppliers() {
        System.out.println("+----------------------------------------------------------------+");
        System.out.println("|                         VIEW SUPPLIERS                         |");
        System.out.println("+----------------------------------------------------------------+");

        if (suppliers.length == 0) {
            System.out.println("No suppliers found.\n");
        } else {
            // Print headings
            System.out.printf("%-15s %-20s\n", "SUPPLIER ID", "SUPPLIER NAME");
            System.out.println("--------------------------------------------------------------");

            // Print each supplier
            for (int i = 0; i < suppliers.length; i++) {
                System.out.printf("%-15s %-20s\n", suppliers[i][0], suppliers[i][1]);
            }
        }
    }

    private static String[][] growItemArray(String[][] items) {
        String[][] temp = new String[items.length+1][6];

        //COPPY ITEMS
        for (int i = 0; i < items.length; i++) {
            temp[i] = items[i];
        }

        return temp;
    }

    private static boolean isOkSupplersAndCategories() {
        boolean ok = true;
        //FRIST CHECK IS THERE HAVE CATEGORIES
        if(categories.length == 0) {
            ok = false;
            System.out.println("OOPS! It seems that you don't have any item categories in the system. \nDo you want to add a new item category? (Y/N)");
            String choice = input.nextLine();
            if (choice.equals("n") || choice.equals("N")) {
                System.exit(0);
            }else{
                clearConsole();
                addNewItemCategory();
            }
        }
        //SECCOND CHECK IS THERE HAVE SUPPLERS
        if(suppliers.length == 0) {
            ok = false;
            System.out.println("OOPS! It seems that you don't have any supplers in the system. \nDo you want to add a new supplier? (Y/N)");
            String choice = input.nextLine();
            if (choice.equals("n") || choice.equals("N")) {
                System.exit(0);
            }else{
                clearConsole();
                addSupplier();
            }
        }

        return ok;
    }

    public static void getItemsSupplierWise() {
        System.out.println("+---------------------------------------------------------------+");
        System.out.println("|                    SEARCH SUPPLIER WISE                       |");
        System.out.println("+---------------------------------------------------------------+");

        boolean searchAgain = true;

        while (searchAgain) {
            System.out.print("Enter Supplier ID: ");
            String id = input.nextLine();

            String supplierName = null;
            for (int i = 0; i < suppliers.length; i++) {
                if (suppliers[i][0].equalsIgnoreCase(id)) {
                    supplierName = suppliers[i][1];
                    break;
                }
            }

            if (supplierName == null) {
                System.out.println("Supplier not found. Try again!");
            } else {
                System.out.println("Supplier Name: " + supplierName);
                System.out.println("+--------+--------------+------------+-------------+------------+------------+");
                System.out.println("| CODE   | DESCRIPTION  | UNIT PRICE | QTY ON HAND | CATEGORY   | SUPPLIER   |");
                System.out.println("+--------+--------------+------------+-------------+------------+------------+");

                boolean found = false;
                for (int i = 0; i < items.length; i++) {
                    if (items[i][5].equalsIgnoreCase(id)) {
                        found = true;
                        System.out.printf("| %-6s | %-12s | %-10s | %-11s | %-10s | %-10s |\n",
                                items[i][0], items[i][1], items[i][2], items[i][3], items[i][4], items[i][5]);
                    }
                }

                if (!found) {
                    System.out.println("|               No items found for this supplier.               |");
                }

                System.out.println("+--------+--------------+------------+-------------+------------+------------+");
            }

            System.out.print("Do you want to do another search? (Y/N): ");
            char again = input.nextLine().trim().charAt(0);
            searchAgain = (again == 'Y' || again == 'y');
            clearConsole();
        }

        stockManagement();

    }

    public static void viewAllItems() {
        System.out.println("+---------------------------------------------------------------+");
        System.out.println("|                           VIEW ITEMS                          |");
        System.out.println("+---------------------------------------------------------------+");

        if (items == null || items.length == 0) {
            System.out.println("No items found.\n");
            return;
        }

        // Table header
        System.out.printf("%-12s %-12s %-12s %-20s %-10s %-10s%n",
                "Item Code", "Supplier ID", "Category ID", "Description", "Price", "Quantity");
        System.out.println("--------------------------------------------------------------------------------");

        // Print all items
        for (String[] item : items) {
            System.out.printf("%-12s %-12s %-12s %-20s %-10s %-10s%n",
                    item[0],  // Item Code
                    item[1],  // Supplier ID
                    item[2],  // Category ID
                    item[3],  // Description
                    item[4],  // Price
                    item[5]); // Quantity
        }
    }

    public static void rankItemsPerUnitPrice() {
        System.out.println("+-------------------------------------------------+");
        System.out.println("|              RANKED UNIT PRICE                   |");
        System.out.println("+-------------------------------------------------+");

        // Copy original items array to a new array for sorting
        String[][] sortedItems = new String[items.length][items[0].length];
        for (int i = 0; i < items.length; i++) {
            System.arraycopy(items[i], 0, sortedItems[i], 0, items[i].length);
        }

        // Sort items by unit price (index 2) ascending order using simple bubble sort
        for (int i = 0; i < sortedItems.length - 1; i++) {
            for (int j = 0; j < sortedItems.length - 1 - i; j++) {
                double price1 = Double.parseDouble(sortedItems[j][2]);
                double price2 = Double.parseDouble(sortedItems[j + 1][2]);

                if (price1 > price2) {
                    String[] temp = sortedItems[j];
                    sortedItems[j] = sortedItems[j + 1];
                    sortedItems[j + 1] = temp;
                }
            }
        }

        // Print header row
        System.out.println("+-------+--------+----------+--------+-----+-----------+");
        System.out.println("| SID   | CODE   | DESC     | PRICE  | QTY | CATEGORY  |");
        System.out.println("+-------+--------+----------+--------+-----+-----------+");

        // Print sorted items
        for (String[] item : sortedItems) {
            System.out.printf("| %-5s | %-6s | %-8s | %-6s | %-3s | %-9s |\n",
                    item[5], item[0], item[1], item[2], item[3], item[4]);
        }

        System.out.println("+-------+--------+----------+--------+-----+-----------+");

        System.out.print("Do you want to go stock manage page? (Y/N) ");
        String choice = input.nextLine();

        if (choice.equalsIgnoreCase("Y")) {
            stockManagement();
        } else {
            System.out.println("Exiting...");
            System.exit(0);
        }
    }



    private final static void clearConsole() {
        final String os = System.getProperty("os.name");
        try {
            if (os.contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (final Exception e) {
            System.out.println("Could not clear screen");
        }
    }
}