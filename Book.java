/**
 * 도서관의 책
 *
 * @author (7팀)
 * @version (2026-12-10)
 */
public class Book implements Comparable<Book>{
    private String bookID;
    private String title;
    private String author;
    private Loan loan;   // 현재 대출 (null = 대출 가능)

    /**
     * 대출이 없는 새 책을 만든다
     * @param bookID  책의 등록번호
     * @param title   책 제목
     * @param author  책 저자
     */
    public Book(String bookID, String title, String author) {
        this.bookID = bookID;
        this.title = title;
        this.author = author;
        this.loan = null;
    }

    /**
     * 이 책의 정보와 대출 상태를 한 줄로 만든다.
     * @return 예: "[bookID] title / author (대출 가능)"
     */
    public String display() {
        String status;
        if (loan == null) {
            status = "대출 가능";
        } else {
            status = "대출 중";
        }
        return "[" + bookID + "] " + title + " / " + author + " (" + status + ")";
    }

    /**
     * 이 책을 대출할 수 있는지 확인한다.
     * @return 현재 대출이 없으면 true 대출 중이면 false
     */
    public boolean checkBook() {
        return loan == null;
    }

    /**
     * 이 책을 새 대출과 연결한다.
     * Loan 생성자에서 호출된다.
     * @param loan  이 책이 속하게 된 대출
     */
    public void link(Loan loan) {
        this.loan = loan;
    }

    /**
     * 이 책과 대출의 연결을 끊어서 다시 대출 가능하게 만든다.
     */
    public void unlink() {
        this.loan = null;
    }

    /**
     * @return 이 책의 책ID
     */
    public String getBookID() {
        return bookID;
    }
    
        /**
     * @return 이 책의 제목
     */
    public String getTitle() {
        return title;
    }

    /**
     * @return 이 책의 저자
     */
    public String getAuthor() {
        return author;
    }
    
    /**
     * 책 ID를 기준으로 두 책의 순서를 비교한다. TreeSet이 정렬할 때 사용
     * @param other  비교할 다른 책
     * @return 이 책이 앞이면 음수, 같으면 0, 뒤면 양수
     */
    public int compareTo(Book other) {
        return this.bookID.compareTo(other.bookID);
    }
}