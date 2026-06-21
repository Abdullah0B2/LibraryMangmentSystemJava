
package assignment1.cpcs203;

public class Member {
    
    //The variables that stored members information
    private  String memberID;
    private  String firstName;
    private  String lastName;
    private  int birthYear;
    
    //This the constructors, to stored members inforamtion for each object
    public Member(String memberID, String firstName, String lastName, int birthYear) {
        this.memberID = memberID;
        this.firstName = firstName;
        this.lastName = lastName;
        this.birthYear = birthYear;
    }
    //Here Getter and Setter for each variable, so I can return values in Main class and modifiy it
    public String getMemberID() {
        return memberID;
    }

    public void setMemberID(String memberID) {
        this.memberID = memberID;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getBirthYear() {
        return birthYear;
    }

    public void setBirthYear(int birthYear) {
        this.birthYear = birthYear;
    }
    //toString method will print the all members information (MemberID , Title , First Name , Last Name , Birth Year)
    public String toString(){
        StringBuilder s = new StringBuilder();
        
        
        s.append("ID= "+ memberID +"\n");
        s.append("Name= "+ firstName +" "+lastName +"\n");
        s.append("Birth Year= "+ birthYear+"\n");
        
        return s.toString();
        
    }         
  
}

