import java.util.ArrayList;

/**
 * 지금까지의 모든 대출을 저장해서
 * 모든 거래 기록이 남도록 한다.
 *
 * @author (7팀)
 * @version (2026-12-10)
 */
public class LoanDB {
    private ArrayList<Loan> loans = new ArrayList<Loan>();

    /**
     * 책의 현재 대출을 찾는다.
     * 반납된 대출은 건너뛴다.
     * @param book  찾을 책
     * @return 그 책의 현재 대출, 또는 대출 중이 아니면 null
     */
    public Loan search(Book book) {
        for (Loan l : loans) {
            if (l.isReturned() == false && l.getBook() == book) {
                return l;
            }
        }
        return null;
    }

    /**
     * 새 대출 기록을 추가한다.
     * @param loan  저장할 대출
     */
    public void save(Loan loan) {
        loans.add(loan);
    }
}