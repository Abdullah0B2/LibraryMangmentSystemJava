
package assignment1.cpcs203;

public class BorrowRecord {
    
    //The variables that stored record details
    private int recordNo;
    private Book book;
    Member member;
    private String fineCode;
    private int severity;
    private double baseFine;
    
    //This the constructors, to stored record details for each object
    public BorrowRecord(int recordNo, Book book, Member member, String fineCode, int severity, double baseFine) {
        this.recordNo = recordNo;
        this.book = book;
        this.member = member;
        this.fineCode = fineCode;
        this.severity = severity;
        this.baseFine = baseFine;
    }
    //This method calculate the final fines by addiding in some conditions if it's needed
    public double CalculateFinalFine(){
        
        //Here, I added the base fine to the final fine so I can start the calculation
        double finalFine = this.baseFine;
        
        //Equation for calculating age
        int age = 2026 - member.getBirthYear();
        
        //If the age under 18, 100 will added to the final fine
        if(age < 18){
           finalFine +=100;
        }
        //If the publish year of book before 2000, 50 will added to the final fine
        if(book.getPublishYear() < 2000){
            finalFine +=50;
        }
        return finalFine;
    }

    //This toString method will print the whole borrow records information and memebers & books inforamtion
    public String toString() {
      StringBuilder s = new StringBuilder();
      
      //Print borrow Record Information
      s.append("=============== Borrow Record Information ===============\n");
      s.append("Record No= "+recordNo+"\n");
      s.append("Fine Code= "+fineCode+"\n");
      s.append("Severity= "+severity+"\n");
      s.append("Base Fine= "+baseFine+"\n\n");
      
      //Print books Inforamtion
      s.append("Book Information\n");
      s.append(book.toString());
      s.append("\n");
      
      //Print members Inforamtion
      s.append("Member Information\n");
      s.append(member.toString());
      s.append("\n");
      
      //Print the total fine caclculateion
      s.append("Total Fine= "+CalculateFinalFine() +"\n");
      
      return s.toString();
    }
}

