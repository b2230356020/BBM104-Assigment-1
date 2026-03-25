import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;

/**
 * Main sınıfı; dosya okuma, komut işleme ve çıktı üretme işlemlerini gerçekleştirir.

 */
public class Main {
    // Date formatter to parse dates in dd/MM/yyyy format.
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    // A map to store the number of allowed days for different types of users
    private static final Map<Class<? extends User>, Integer> allowedDaysMap = new HashMap<>();
    static {
        allowedDaysMap.put(Student.class, 30);     // Students can borrow items for 30 days.
        allowedDaysMap.put(AcademicMember.class, 15);     // Academic Members can borrow for 15 days.
        allowedDaysMap.put(GuestUser.class, 7);     // Guest Users can borrow for 7 days.
    }
    // Maps to store users and library items by their IDs.
    static Map<String, User> users = new TreeMap<>();
    static Map<String, LibraryItem> items = new TreeMap<>();

    // List to store output lines for the final result.
    static List<String> outputLines = new ArrayList<>();

    public static void readUsers(String filename) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(filename));
        String line;

        // Read each line of the file
        while ((line = br.readLine()) != null) {
            String[] parts = line.split(",");

            // Depending on the user type, create the appropriate user object and add it to the 'users' map
            String userType = parts[0];
            if (userType.equals("S")) {
                User Student = new Student(parts[2], parts[1], parts[3], parts[4], parts[5], parts[6]);
                users.put(parts[2], Student);
            }
            else if (userType.equals("A")) {
                User AcademicMember = new AcademicMember(parts[2], parts[1], parts[3], parts[4], parts[5], parts[6]);
                users.put(parts[2], AcademicMember);
            }
            else if (userType.equals("G")) {
                User GuestUser = new GuestUser(parts[2], parts[1], parts[3], parts[4]);
                users.put(parts[2], GuestUser);
            }
        }
        br.close();
    }

    public static void readItems(String filename) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(filename));
        String line;

        // Read each line of the file
        while ((line = br.readLine()) != null) {
            String[] parts = line.split(",");
            // Depending on the item type, create the appropriate library item and add it to the 'items' map
            String itemTypeCode = parts[0];

            if (itemTypeCode.equals("B")) {
                LibraryItem Book = new Book(parts[1], parts[2], parts[3], parts[4], parts[5]);
                items.put(parts[1], Book);
            }
            else if (itemTypeCode.equals("M")) {
                LibraryItem Magazine = new Magazine(parts[1], parts[2], parts[3], parts[4], parts[5]);
                items.put(parts[1], Magazine);
            }
            else if (itemTypeCode.equals("D")) {
                LibraryItem DVD = new DVD(parts[1], parts[2], parts[3], parts[4], parts[5], parts[6]);
                items.put(parts[1], DVD);
            }
        }
        br.close();
    }

    public static void processBorrow(String userID, String itemID, String borrowDate) {
        User user = users.get(userID);
        LibraryItem item = items.get(itemID);
        LocalDate currentDate = LocalDate.parse(borrowDate, DATE_FORMATTER);

        // Check for overdue items, applying penalties if necessary
        Iterator<BorrowRecord> iter = user.getBorrowedItems().iterator();

        int allowedDays = allowedDaysMap.get(user.getClass());

        while (iter.hasNext()) {
            BorrowRecord borrowRecord = iter.next();
            LocalDate bDate = LocalDate.parse(borrowRecord.borrowDate, DATE_FORMATTER);

            long diff = ChronoUnit.DAYS.between(bDate, currentDate);

            if (diff >= allowedDays) {
                LibraryItem overdueItem = borrowRecord.item;
                overdueItem.returnItem();
                iter.remove();
                user.penalty += 2;     // Add a penalty for overdue items
            }
        }

        // If the user has exceeded the penalty limit, deny borrowing
        if (user.getPenalty() >= 6) {
            outputLines.add(user.name + " cannot borrow " + item.title + ", you must first pay the penalty amount! " + (int)user.getPenalty() + "$");
            return;
        }

        // If the user has exceeded their borrowing limit, deny borrowing
        if (user.getBorrowedItems().size() >= user.getMaxItems()) {
            outputLines.add(user.name + " cannot borrow " + item.title + ", since the borrow limit has been reached!");
            return;
        }

        // Check if the user is trying to borrow restricted items
        if (user instanceof Student && item.type.equalsIgnoreCase("reference")) {
            outputLines.add(user.name + " cannot borrow reference item!");
            return;
        }
        if (user instanceof GuestUser && (item.type.equalsIgnoreCase("rare") || item.type.equalsIgnoreCase("limited"))) {
            outputLines.add(user.name + " cannot borrow " + item.type + " item!");
            return;
        }

        // Check if the item is available for borrowing
        if (!item.isAvailable()) {
            BorrowRecord current_borrowRecord = item.borrowRecord;
            User currentHolder = users.get(current_borrowRecord.userID);

            int allowedDaysHolder = allowedDaysMap.get(currentHolder.getClass());
            Iterator<BorrowRecord> iterHolder = currentHolder.getBorrowedItems().iterator();

            while(iterHolder.hasNext()){
                BorrowRecord borrowRecord = iterHolder.next();
                LocalDate BorrowDate = LocalDate.parse(borrowRecord.borrowDate, DATE_FORMATTER);

                long diff = ChronoUnit.DAYS.between(BorrowDate, currentDate);

                if(diff >= allowedDaysHolder) {
                    LibraryItem overdueItem = borrowRecord.item;
                    overdueItem.returnItem();
                    iterHolder.remove();
                    currentHolder.penalty += 2;
                }
            }

            if (!item.isAvailable()) {
                outputLines.add(user.name + " cannot borrow " + item.title + ", it is not available!");
                return;
            }
        }

        // Borrow the item if all checks pass
        BorrowRecord borrowRecord = new BorrowRecord(item, borrowDate, userID, user.name);
        user.addBorrowedItem(borrowRecord);
        item.borrowItem(borrowRecord);
        outputLines.add(user.name + " successfully borrowed! " + item.title);
    }

    // Handles the return process for a user and an item.
    // It removes the borrow record and updates the item’s availability.
    public static void processReturn(String userID, String itemID) {
        User user = users.get(userID);
        LibraryItem item = items.get(itemID);

        boolean found = false;
        Iterator<BorrowRecord> iter = user.getBorrowedItems().iterator();

        while (iter.hasNext()) {
            BorrowRecord br = iter.next();

            if (br.item.ID.equals(itemID)) {
                iter.remove();
                item.returnItem();
                found = true;
                break;
            }
        }
        if (found)
            outputLines.add(user.name + " successfully returned " + item.title);

        else
            outputLines.add(user.name + " failed to return " + item.title);
    }
     // Processes a payment for penalties.
     // If the user has a penalty, it resets the penalty to 0.
    public static void processPay(String userID) {
        User user = users.get(userID);

        if (user.getPenalty() > 0) {
            outputLines.add(user.name + " has paid penalty");
            user.penalty = 0;
        }
        else {
            outputLines.add("No penalty to pay for " + user.name);
        }
    }
     // Displays all users' information in the output.
    public static void processDisplayUsers() {
        outputLines.add("");
        outputLines.add("");

        for (User user : users.values()) {
            outputLines.add(user.getDisplayInfo());
        }
    }
    // Displays all items' information in the output.
    public static void processDisplayItems() {
        outputLines.add("");

        for (LibraryItem item : items.values()) {
            outputLines.add(item.getItemInfo());
        }
    }

    public static void processCommands(String filename) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(filename));
        String line;

        // Read each command and execute the corresponding method
        while ((line = br.readLine()) != null) {
            String[] parts = line.split(",");
            String command = parts[0];

            switch (command) {
                case "borrow":
                    processBorrow(parts[1], parts[2], parts[3]);
                    break;
                case "return":
                    processReturn(parts[1], parts[2]);
                    break;
                case "pay":
                    processPay(parts[1]);
                    break;
                case "displayUsers":
                    processDisplayUsers();
                    break;
                case "displayItems":
                    processDisplayItems();
                    break;
                default:
                    // Bilinmeyen komut
                    break;
            }
        }
        br.close();
    }

    // Writes the output results to the specified file.
    public static void writeOutput(String filename) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter(filename));

        for (String s : outputLines) {
            bw.write(s);
            bw.newLine();
        }
        bw.close();
    }

    public static void main(String[] args) {
        try {
            readItems(args[0]);
            readUsers(args[1]);
            processCommands(args[2]);
            writeOutput(args[3]);
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }
}