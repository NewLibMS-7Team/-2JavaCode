import java.time.*;
/**
 * Loan은 이용자가 책을 대출한 정보를 나타내는 대출 클래스이다.
 *
 * @author (Team 7)
 * @version (2026-11-26)
 */

 
public class Loan {
 
    private LocalDate loanDate;  
    private LocalDate dueDate;   
 
    /**
     * Loan class constructor     
     * 
     * @param  user  책을 대출하는 이용자
     * @param  book  대출되는 책
     */
    public Loan(User user, Book book) {
        this.user = user;
        this.book = book;
 
        loanDate = LocalDate.now();
        dueDate = loanDate.plusDays(14);
    }
    
    public boolean checkDueDate(){
        boolean result;
        if(LocalDate.now() > dueDate){
            return result;
        }
    }
    
     /**
     * 대출정보(이용자, 책, 대출일시, 반납기한)를 화면에 출력한다. 
     *
     */
    public void display() {
        System.out.println("[대출정보]");
        user.display();
        book.display();
        System.out.println("대출일시: " + loanDate);
        System.out.println("반납기한: " + dueDate);
    }
}