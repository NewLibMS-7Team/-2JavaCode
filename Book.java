/**
 * book은 도서관에 등록된 책 클래스이다.
 *
 * @author (Team 7)
 * @version (2026-12-13)
 */
public class Book implements Comparable<Book> {

    private String bookID;
    private String title;
    private String author;
    private Loan loan;    // null이면 대출 가능

    /** book class constructor
     *
     * @param  bookID  책의 등록번호 (바코드)
     * @param  title   책의 제목
     * @param  author  책의 저자
     */
    public Book(String bookID, String title, String author) {
        this.bookID = bookID;
        this.title = title;
        this.author = author;
        this.loan = null;   // 초기 상태: 대출 가능
    }

    /**
     * 대출가능한 책인지 여부를 체크한다.
     *
     * @return  현재 대출 중이 아니면 true, 대출 중이면 false
     */
    public boolean checkBook() {
        return loan == null;
    }

    /**
     * 대출 정보를 책에 연결한다.
     *
     * @param  loan  연결할 대출 객체
     */
    public void link(Loan loan) {
        this.loan = loan;
    }

    /**
     * 대출 정보와의 연결을 해제한다.
     */
    public void unlink() {
        this.loan = null;
    }

    /**
     * 책의 정보(등록번호, 제목, 저자, 대출 가능 여부)를 화면에 출력한다.
     */
    public void display() {
        String state = checkBook() ? "대출 가능" : "대출 중";
        System.out.println("책: [" + bookID + "] " + title + " / " + author + " (" + state + ")");
    }

    /**
     * TreeSet이 bookID 오름차순으로 정렬하도록 비교한다.
     */
    public int compareTo(Book other) {
        return this.bookID.compareTo(other.bookID);
    }

    public String getBookID() { return bookID; }
    public String getTitle()  { return title; }
    public String getAuthor() { return author; }
    public Loan getLoan()     { return loan; }
}