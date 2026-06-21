
package assignment1.cpcs203;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class LibrarySystem {
    
    //The arrays stored books , members , borrow records and fine rulse
    static Book[] books;
    static Member[] members;
    static BorrowRecord[] records;
    static double[][] fineRule;
    
    //String array store fine types
    static String[] fineCodes = {
        "LateReturn",
        "DamagedBook",
        "LostBook"};
    
    //Static variables for differnt types of index used in methods
    static int bookIndex = 0;
    static int memberIndex = 0;
    static int recordIndex = 0;
    
    //Method search books array by using ISBN to find the borrowed book
    public static Book findBook(String isbn){
    
        //For loop to verification ISBN of the borrowed book and comparing it with actual ISBN, return null if not found
        for(int i =0;i < bookIndex;i++){
            if(books[i].getIsbn().equals(isbn))
                return books[i];
        } 
        return null;
    }
    
    //Method search members array by using memebrID to find the borrower member
    public static Member findMember(String memberID){
        
        //For loop to verification memberID of borrower member and comparing it with actual memberID, return null if not found
       for(int i =0;i < memberIndex;i++){ 
           if (members[i].getMemberID().trim().equalsIgnoreCase(memberID.trim()))
               return members[i];
    }
       return null;
    }
    
    public static void main(String[] args) throws FileNotFoundException {

        File file1 = new File("input(1).txt");
        
        //Cheking if file exist , print warning if not found
        if(!file1.exists()){
            System.out.println("File not found!");
            return;
        }
        
        //Put file1 inside the scanner to able to scan it 
        Scanner in = new Scanner(file1);
        
        PrintWriter pen = new PrintWriter("LibraryDB.txt");
        
        //Read length of arrays form input text
        int readBook = in.nextInt();
        int readMember = in.nextInt();
        int readFineRules = in.nextInt();
        int raedBorrowRecord = in.nextInt();
        
        //Place the arrays length
        books = new Book[readBook];
        members = new Member[readMember];
        records = new BorrowRecord[raedBorrowRecord];
        fineRule = new double[readFineRules][];

        //While loop read the whole input text
        while (in.hasNext()) {
            
            //String command reads the whole input file, for searching the keywords that identifies the operation to perform
            String command = in.next();
            if (command.equals("AddBook")) {

                //Read the books details from input file
                String isbn = in.next();
                String title = in.next();
                String author = in.next();
                int publishYear = in.nextInt(); 
                
                //Call the AddBook to store new book objct 
                AddBook(isbn, title, author, publishYear);

            } else if (command.equals("AddMember")) {

                //Read the members details from input file
                String memberID = in.next().trim();
                String firstName = in.next().trim();
                String lastName = in.next().trim();
                int birthYear = in.nextInt();
                
                //Call the AddMember to store new member objct
                AddMember(memberID, firstName, lastName, birthYear);
                
            } else if (command.equals("AddFineRule")) {
                
                //Read the fineCodes details from input file
                String fineCode = in.next();
                int severityLevels = in.nextInt();
                
                //Call the AddFineRule to store fine amount
                AddFineRule(fineCode, severityLevels, in);

            } else if(command.equals("IssueBorrow")){
                
                /*
                Search for arrays
                Search for books by ISBN
                Search for members by memberID
                Search for fineCodes to locate the correct row in fineRule
                */
                String isbn = in.next().trim();
                String memberID = in.next().trim();
                String fineCode = in.next().trim();
                int severity = in.nextInt();
      
                    //For loop Searching if fine index matching fine code 
                int fineIndex = 0;
                for(int i = 0;i < fineCodes.length;i++){
                    if(fineCodes[i].equals(fineCode)){
                        fineIndex = i;
                        break;
                    }
                    }
                
                     //Call the generateBorrow if fine code was found
                     if(fineIndex >= 0){  
                    generateBorrow(isbn, memberID, fineIndex, severity,0.0);    
                    }
            }
            else if(command.equals("Quit")){
                for(int i = 0; i < recordIndex; i++){
        pen.println(records[i].toString());
                }
            //Print the total for each member    
            printBorrowsPerMember(pen);
            //Close the output file
                pen.close();
                //Close the Scanner
                in.close();
                
            break;
        }
        }
    }
    //This method store new book object in books array
    public static void AddBook(String isbn, String title, String author, int publishYear) {
        //Check if ther is space available
        if (bookIndex < books.length) {
            books[bookIndex] = new Book(isbn, title, author, publishYear);
            bookIndex++;
        }
    }
    //This method store new member object in members array
    public static void AddMember(String memberID, String firstName, String lastName, int birthYear) {
        //Check if there is space available
        if (memberIndex < members.length) {
            members[memberIndex] = new Member(memberID, firstName, lastName, birthYear);
            memberIndex++;
        }
    }
   //This method store fine amounts for each fine code
    public static void AddFineRule(String fineCode, int severityLevels, Scanner in) {
        //Search fineCodes array to matching the index 
        int fineCodeIndex = 0;
        for (int i = 0; i < fineCodes.length; i++) {
            if (fineCodes[i].equals(fineCode)) {
                fineCodeIndex = i;
                break;
            }
        }
        //If fine code found, store fine amount for each severity
        if (fineCodeIndex >=0) {
            fineRule[fineCodeIndex] = new double[severityLevels];

            for (int i = 0; i < severityLevels; i++) {
                double fineAmount = in.nextDouble();
                fineRule[fineCodeIndex][i] = fineAmount;
            }
        }
    }
    //This method will store a new borrow record using book, member and fine details
    public static void generateBorrow(String isbn,String memberID,int fineCode,int severity,double baseFine){
        /*
        Search for book by ISBN
        Search for member by memberID
        */
        Book borrowBook = findBook(isbn.trim());
        Member searchMember = findMember(memberID.trim());
        
        int rowFineIndex = fineCode;
        //If book and member exist, Create borrow record
        if(borrowBook != null&& searchMember != null){
          baseFine = fineRule[rowFineIndex][severity-1];
          records[recordIndex] = new BorrowRecord(recordIndex +1, borrowBook, searchMember, fineCodes[rowFineIndex], severity, baseFine);
            recordIndex++;
        }
    }
        //Method print the whole borrow record inforamation to the output file
        public static void printBorrow(BorrowRecord record, PrintWriter pen){
            pen.println(record.toString());
          
        }
        //Method print a summary report for toatl borrowing record for each member  
        public static void printBorrowsPerMember(PrintWriter pen){
          
          pen.println();
          pen.println("-------- Total Borrow(s) Per Member --------");
          //Print the Members information with total borrwos
          pen.printf("%-14s%-15s%-2s%n","Member ID","Name","Total Borrows");
          
          //Nested loop to counting number of borrowes for each member
          for(int i = 0;i < memberIndex;i++){
              int count = 0;
          
              //Check if each record member matching current member
              for(int j =0;j < recordIndex;j++ ){      
                  if(records[j].member == members[i]){
                      count++;
                  }
              }
                  //Print member summary with total borrow number
                  pen.printf("%-14s%-15s%-1d%n",members[i].getMemberID(),members[i].getFirstName()+" "+members[i].getLastName(),count);
          }
        }
        }



