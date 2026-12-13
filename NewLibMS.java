import java.util.ArrayList;

/**
 * 도서관 시스템의 메인 컨트롤러.
 * MyApp이 이 메서드들을 호출하고, 각 메서드는 사용자에게 보여줄 메시지를 돌려준다.
 *
 * @author (7팀)
 * @version (2026-12-14)
 */
public class NewLibMS {
    private BookDB bookDB;
    private UserDB userDB;
    private LoanDB loanDB;

    /**
     * 비어 있는 책DB, 이용자DB, 대출DB로 시스템을 만든다.
     */
    public NewLibMS() {
        bookDB = new BookDB();
        userDB = new UserDB();
        loanDB = new LoanDB();
    }

    /**
     * 새 이용자를 등록한다.
     * 
     * @param userID  이용자 ID (학번)
     * @param name    이용자 이름
     * @return 새 이용자의 정보, 또는 이미 등록되어 있으면 오류 메시지
     */
    public String registerNewBorrower(String userID, String name) {
        User result = userDB.searchID(userID);

        if (result != null) {
            return "이미 등록되어있는 이용자입니다.";
        } else {
            User user = new User(userID, name);
            userDB.save(user);
            return "등록 완료\n" + user.display();
        }
    }

    /**
     * 새 책을 등록한다.
     * 
     * @param bookID  책의 등록번호
     * @param title   책 제목
     * @param author  책 저자
     * @return 새 책의 정보, 또는 ID가 중복되면 오류 메시지
     */
    public String registerNewBook(String bookID, String title, String author) {
        Book result = bookDB.searchID(bookID);

        if (result != null) {
            return "이미 등록된 책입니다. (중복된 등록번호: " + bookID + ")";
        } else {
            Book book = new Book(bookID, title, author);
            bookDB.save(book);
            return "등록 완료\n" + book.display();
        }
    }

    /**
     * 이용자 한 명에게 책 한 권을 대출한다.
     * 
     * @param bookID  대출할 책의 ID
     * @param userID  이용자의 ID
     * @return 대출 정보(반납기한 포함), 또는 오류 메시지
     */
    public String borrowBook(String bookID, String userID) {
        Book book = bookDB.searchID(bookID);
        User user = userDB.searchID(userID);

        if (book != null && user != null) {
            boolean bookResult = book.checkBook();
            boolean userResult = user.checkUser();

            if (bookResult == false && userResult == false) {
                return "책 대출불가능. & 이용자 대출불가능.";
            } else if (bookResult == true && userResult == false) {
                return "책 대출가능. & 이용자 대출불가능.";
            } else if (bookResult == false && userResult == true) {
                return "책 대출불가능. & 이용자 대출가능.";
            } else {
                Loan loan = new Loan(user, book);
                loanDB.save(loan);
                return loan.display();   // 반납기한 고지
            }
        } else {
            return "책 또는 학생증이 등록되어있지 않습니다.";
        }
    }

    /**
     * 책 한 권을 반납한다. 대출 기록은 LoanDB에 그대로 남는다.
     * 
     * @param bookID  반납할 책의 ID
     * @return 반납 완료 안내 (연체 시 연체 안내 포함), 또는 오류 메시지
     */
    public String returnBook(String bookID) {
        Book resultBook = bookDB.searchID(bookID);
        if (resultBook == null) {
            return "등록된 도서가 아닙니다.";
        }

        Loan resultLoan = loanDB.search(resultBook);
        if (resultLoan == null) {
            return "해당 책이 대출 중이 아닙니다.";
        }

        String text = "";
        boolean result = resultLoan.checkDueDate();
        if (result == false) {
            text += processOverdue() + "\n";
        }

        User user = resultLoan.getUser();
        resultLoan.unlink();
        user.unlink(resultLoan);
        resultLoan.markReturned();   // 반납일 기록 (거래 기록으로 남김)
        return text + "반납 완료\n" + resultBook.display();
    }

    /**
     * 제목 또는 저자로 책을 검색한다.
     * 
     * @param keyword  검색어 (제목 또는 저자)
     * @return 검색된 책 목록 (대출 가능 여부 포함), 또는 오류 메시지
     */
     public String searchBook(String keyword) {
        if (checkInput(keyword) == false) {
            return "검색어를 입력하세요.";
        }

        ArrayList<Book> books = bookDB.search(keyword);
        if (books.isEmpty()) {
            return "일치하는 도서가 없습니다.";
        }

        String text = "";
        for (Book book : books) {
            text += book.display() + "\n";   // display()가 isAvailable()로 대출 가능 여부를 표시한다
        }
        return text;
    }

    /**
     * 지금 대출할 수 있는 모든 책을 책 ID 순서로 보여준다.
     * 
     * @return 대출 가능한 책 목록 또는 책이 없다는 메시지
     */
    public String displayBooksForLoan() {
        return bookDB.displayAvailableBooks();
    }

    /**
     * 현재 대출 중인 모든 책을 책 ID 순서로 보여준다.
     * 
     * @return 대출 중인 책 목록, 또는 책이 없다는 메시지
     */
    public String displayBooksOnLoan() {
        return bookDB.displayLoanedBooks();
    }

    /**
     * 검색어가 비어 있지 않은지 확인한다. (SearchBook의 checkInput)
     * @param keyword  확인할 검색어
     * @return 검색어가 있으면 true, 비어 있으면 false
     */
    private boolean checkInput(String keyword) {
        if (keyword == null || keyword.trim().isEmpty() == true) {
            return false;   // 검색어가 비어 있음
        }
        return true;
    }

    /**
     * 연체된 반납을 처리한다. (ReturnBook의 processOverdue)
     * @return 연체 안내 메시지
     */
    private String processOverdue() {
        return "연체된 도서입니다.";
    }
}
 