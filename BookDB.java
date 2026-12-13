import java.util.*;
/**
 * 등록된 모든 책을 책 ID 순서로 정렬해서 저장한다.
 *
 * @author (7팀)
 * @version (2026-12-10)
 */
public class BookDB {
    private TreeSet<Book> books = new TreeSet<Book>();

    /**
     * 책 ID로 책을 찾는다.
     * @param bookID  찾을 책 ID
     * @return 일치하는 책 또는 등록되어 있지 않으면 null
     */
    public Book searchID(String bookID) {
        for (Book b : books) {
            if (b.getBookID().equals(bookID)) {
                return b;
            }
        }
        return null;
    }

    /**
     * 새 책을 데이터베이스에 추가한다.
     * @param book  저장할 책
     */
    public void save(Book book) {
        books.add(book);
    }

    /**
     * 지금 대출할 수 있는 모든 책을 보여준다
     * @return 대출 가능한 책 또는 없으면 오류 메시지
     */
    public String displayAvailableBooks() {
        String text = "";
        boolean found = false;
        for (Book book : books) {
            boolean result = book.checkBook();
            if (result == true) {
                text += book.display() + "\n";
                found = true;
            }
        }
        return text;
    }

    /**
     * 현재 대출 중인 모든 책을 보여준다
     * @return 대출 중인 책 또는 없으면 오류 메시지
     */
    public String displayLoanedBooks() {
        String text = "";
        for (Book book : books) {
            boolean result = book.checkBook();
            if (result == false) {
                text += book.display() + "\n";
            }
        }
        return text;
    }
    
        /**
     * 제목 또는 저자에 검색어가 들어 있는 책을 모두 찾는다.
     * @param keyword  검색어 (제목 또는 저자)
     * @return 일치하는 책 목록, 없으면 빈 목록
     */
    public ArrayList<Book> search(String keyword) {
        ArrayList<Book> result = new ArrayList<Book>();
        for (Book b : books) {
            if (b.getTitle().contains(keyword) || b.getAuthor().contains(keyword)) {
                result.add(b);
            }
        }
        return result;
    }
}