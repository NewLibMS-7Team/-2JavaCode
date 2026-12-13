import java.time.*;
import java.util.*;

/**
 * user는 책을 대출할 수 있는 도서관 이용자 클래스이다.
 *
 * @author (Team 7)
 * @version (2026-12-13)
 */
public class User {

    public static final int MAX_LOANS = 3;   // 최대 대출 권수

    private String userID;   // 학번
    private String name;
    private ArrayList<Loan> loans;
    private LocalDate suspendedUntil;   // 연체로 인한 대출 정지 종료일 (null이면 정지 없음)

    /**
     * user class constructor
     *
     * @param  userID  이용자의 학번
     * @param  name    이용자의 이름
     */
    public User(String userID, String name) {
        this.userID = userID;
        this.name = name;
        this.loans = new ArrayList<Loan>();
        this.suspendedUntil = null;
    }

    /**
     * 대출가능한 이용자인지 여부를 체크한다.
     *
     * @return  대출 중인 책이 3권 미만이고 대출 정지 중이 아니면 true
     */
    public boolean checkUser() {
        if (loans.size() >= MAX_LOANS) {
            return false;
        }
        if (suspendedUntil != null && !LocalDate.now().isAfter(suspendedUntil)) {
            return false;
        }
        return true;
    }

    /**
     * 대출 정보를 이용자에게 연결한다.
     *
     * @param  loan  연결할 대출 객체
     */
    public void link(Loan loan) {
        loans.add(loan);
    }

    /**
     * 대출 정보와의 연결을 해제한다.
     *
     * @param  loan  해제할 대출 객체
     */
    public void unlink(Loan loan) {
        loans.remove(loan);
    }

    /**
     * 연체 처리: 연체 일수만큼 대출 정지 기간을 갱신한다.
     *
     * @param  overdueDays  연체 일수
     */
    public void processOverdue(long overdueDays) {
        LocalDate start = LocalDate.now();
        if (suspendedUntil != null && suspendedUntil.isAfter(start)) {
            start = suspendedUntil;   // 이미 정지 중이면 이어서 연장
        }
        suspendedUntil = start.plusDays(overdueDays);
        System.out.println("연체 " + overdueDays + "일: " + suspendedUntil + "까지 대출 정지");
    }

    /**
     * 이용자의 정보(이름, 학번, 대출 권수)를 화면에 출력한다.
     */
    public void display() {
        System.out.println("이용자: " + name + " (학번: " + userID + ", 대출 " + loans.size() + "/" + MAX_LOANS + ")");
    }

    public String getUserID()            { return userID; }
    public String getName()              { return name; }
    public int getLoanCount()            { return loans.size(); }
    public LocalDate getSuspendedUntil() { return suspendedUntil; }
}