import java.util.ArrayList;

/**
 * 책을 대출할 수 있는 도서관 이용자 클래스.
 * 이용자는 동시에 3권 미만의 책을 대출할 수 있다.
 *
 * @author (7팀)
 * @version (2026-12-14)
 */
public class User {
    private String name;
    private String userID;
    private ArrayList<Loan> loans;   // 현재 대출 목록

    /**
     * 대출이 없는 새 이용자를 만든다.
     * @param name    이용자의 이름
     * @param userID  이용자의 학번 (이용자 ID)
     */
    public User(String userID, String name) {
        this.name = name;
        this.userID = userID;
        this.loans = new ArrayList<Loan>();
    }

    /**
     * 이용자의 정보를 한 줄로 만든다.
     * @return 예: "[S001] Elius (대출 중: 1권)"
     */
    public String display() {
        return "[" + userID + "] " + name + " (대출 중: " + loans.size() + "권)";
    }

    /**
     * 이 이용자가 책을 더 대출할 수 있는지 확인한다.
     * @return 현재 대출 중인 책이 3권 미만이면 true
     */
    public boolean checkUser() {
        return loans.size() < 3;
    }

    /**
     * 이 이용자의 현재 대출 목록에 새 대출을 추가한다.
     * Loan 생성자에서 호출된다.
     * @param loan  새 대출
     */
    public void link(Loan loan) {
        loans.add(loan);
    }

    /**
     * 이 이용자의 현재 대출 목록에서 대출을 삭제한다.
     * 책을 반납할 때 NewLibMS.returnBook()에서 호출된다.
     * @param loan  삭제할 대출
     */
    public void unlink(Loan loan) {
        loans.remove(loan);
    }

    /**
     * @return 이 이용자의 학번 (이용자 ID)
     */
    public String getUserID() {
        return userID;
    }
}