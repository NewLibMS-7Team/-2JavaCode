import java.util.Scanner;

/**
 * 프로그램을 시작하는 클래스.
 * 메뉴 번호를 입력받아 NewLibMS의 유스케이스를 실행하는 CLI 화면이다.
 *
 * @author (7팀)
 * @version (2026-12-13)
 */
public class MyApp
{
    private NewLibMS lib;
    private Scanner sc;

    /**
     * NewLibMS와 입력용 Scanner를 만든다.
     */
    public MyApp()
    {
        lib = new NewLibMS();
        sc = new Scanner(System.in);
    }

    /**
     * 메뉴를 반복해서 보여주고, 선택한 유스케이스를 실행해 결과를 출력한다.
     * 0을 입력하면 종료한다.
     */
    public void run()
    {
        boolean running = true;

        while (running == true)
        {
            printMenu();
            String choice = ask("선택");

            switch (choice)
            {
                case "1" :
                    registerNewBorrower();
                    break;
                case "2" :
                    registerNewBook();
                    break;
                case "3" :
                    borrowBook();
                    break;
                case "4" :
                    returnBook();
                    break;
                case "5" :
                    searchBook();
                    break;
                case "6" :
                    System.out.println(lib.displayBooksForLoan());
                    break;
                case "7" :
                    System.out.println(lib.displayBooksOnLoan());
                    break;
                case "0" :
                    System.out.println("프로그램을 종료합니다.");
                    running = false;
                    break;
                default :
                    System.out.println("잘못된 선택입니다. 0 ~ 7 사이의 번호를 입력하세요.");
                    break;
            }
        }
    }

    /**
     * 학번과 이름을 입력받아 새 이용자를 등록한다.
     */
    private void registerNewBorrower()
    {
        String userID = ask("Enter the User's ID");
        String name = ask("Enter the User's name");

        if (userID.equals("") || name.equals(""))
        {
            System.out.println("모든 칸을 입력하세요.");
        }
        else
        {
            System.out.println(lib.registerNewBorrower(userID, name));
        }
    }

    /**
     * 등록번호, 제목, 저자를 입력받아 새 책을 등록한다.
     */
    private void registerNewBook()
    {
        String bookID = ask("Enter the Book ID");
        String title = ask("Enter the Title");
        String author = ask("Enter the Author");

        if (bookID.equals("") || title.equals("") || author.equals(""))
        {
            System.out.println("모든 칸을 입력하세요.");
        }
        else
        {
            System.out.println(lib.registerNewBook(bookID, title, author));
        }
    }

    /**
     * 등록번호와 학번을 입력받아 책을 대출한다.
     */
    private void borrowBook()
    {
        String bookID = ask("Enter the Book ID");
        String userID = ask("Enter the User's ID");

        if (bookID.equals("") || userID.equals(""))
        {
            System.out.println("모든 칸을 입력하세요.");
        }
        else
        {
            System.out.println(lib.borrowBook(bookID, userID));
        }
    }

    /**
     * 등록번호를 입력받아 책을 반납한다.
     */
    private void returnBook()
    {
        String bookID = ask("Enter the Book ID");

        if (bookID.equals(""))
        {
            System.out.println("모든 칸을 입력하세요.");
        }
        else
        {
            System.out.println(lib.returnBook(bookID));
        }
    }

    /**
     * 검색어를 입력받아 책을 검색한다.
     * 빈 입력은 NewLibMS의 checkInput()이 확인한다.
     */
    private void searchBook()
    {
        String keyword = ask("Enter the Title or Author");
        System.out.println(lib.searchBook(keyword));
    }

    /**
     * 메뉴를 화면에 출력한다.
     */
    private void printMenu()
    {
        System.out.println();
        System.out.println("========== NewLibMS ==========");
        System.out.println("1. Register New Borrower");
        System.out.println("2. Register New Book");
        System.out.println("3. Borrow Book");
        System.out.println("4. Return Book");
        System.out.println("5. Search Book");
        System.out.println("6. Display Books For Loan");
        System.out.println("7. Display Books On Loan");
        System.out.println("0. 종료");
    }

    /**
     * 안내 문구를 출력하고 한 줄을 입력받는다.
     *
     * @param prompt  보여줄 안내 문구
     * @return 앞뒤 공백을 지운 입력 글자
     */
    private String ask(String prompt)
    {
        System.out.print(prompt + " > ");
        return sc.nextLine().trim();
    }

    /**
     * main 메서드
     *
     */
    public static void main(String[] args)
    {
        MyApp app = new MyApp();
        app.run();
    }
}