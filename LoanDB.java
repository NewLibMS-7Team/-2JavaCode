import java.util.*;
/**
 * LoanDB는 대출DB 클래스이다.
 *
 * @author (Team 7)
 * @version (2026-11-26)
 */

 
public class LoanDB {
 
    ArrayList<Loan> loans = new ArrayList<Loan>();  
    /**
     * 새로운 대출을 대출DB에 저장한다.
     *
     * @param  loan  저장할 대출 객체
     */
    public void save(Loan loan) {
        loans.add(loan);
    }
}