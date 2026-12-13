import java.time.LocalDate;

/**
 * 대출 기록 한 건: 어떤 이용자가 어떤 책을 언제 대출했는지 나타낸다.
 * 대출 정보는 삭제하지 않는다. 반납된 대출은 반납일(returnDate)을 기록으로 남긴다.
 *
 * @author (7팀)
 * @version (2026-12-14)
 */
public class Loan {
    private User user;
    private Book book;
    private LocalDate loanDate;
    private LocalDate dueDate;
    private LocalDate returnDate;   // null = 아직 반납하지 않음

    /**
     * 오늘 날짜로 대출 정보를 만들고(반납기한은 14일 후),
     * 이용자와 책 모두에 연결한다.
     * @param user  책을 대출하는 이용자
     * @param book  대출되는 책
     */
    public Loan(User user, Book book) {
        this.user = user;
        this.book = book;
        this.loanDate = LocalDate.now();
        this.dueDate = loanDate.plusDays(14);
        this.returnDate = null;

        user.link(this);
        book.link(this);
    }

    /**
     * 대출 정보를 한 줄로 만든다.
     * @return 책 등록번호, 학번, 대출일, 반납기한
     */
    public String display() {
        return "대출: " + book.getBookID() + " -> " + user.getUserID()
                + " (대출일 " + loanDate + ", 반납기한 " + dueDate + ")";
    }

    /**
     * 책이 반납기한 안에 반납되는지 확인한다.
     * @return 오늘이 반납기한 당일이거나 그 전이면 true, 연체되었으면 false
     */
    public boolean checkDueDate() {
        LocalDate today = LocalDate.now();        

        if (today.isAfter(dueDate) == true) {
            return false;  
        } else {
            return true;  
        }
    }

    /**
     * 책과 이 대출 정보의 연결을 해제하여 책을 대출 가능하게 만든다.
     */
    public void unlink() {
        book.unlink();
    }

    /**
     * 오늘 날짜를 반납일로 기록한다.
     * 대출 정보는 거래 기록으로 LoanDB에 남는다.
     */
    public void markReturned() {
        returnDate = LocalDate.now();
    }

    /**
     * @return 이미 반납된 대출이면 true
     */
    public boolean isReturned() {
        return returnDate != null;
    }

    /**
     * @return 이 대출의 이용자
     */
    public User getUser() {
        return user;
    }

    /**
     * @return 이 대출의 책
     */
    public Book getBook() {
        return book;
    }
}