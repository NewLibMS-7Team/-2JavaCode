import java.util.Scanner;

/**
 * 프로그램을 시작하는 클래스.
 * 메뉴 번호를 입력받아 NewLibMS의 유스케이스를 실행하는 CLI 화면이다.
 *
 * @author (7팀)
 * @version (2026-12-14)
 */
public class MyApp
{
    public static void main(String[] args)
    {
        NewLibMS lib = new NewLibMS();
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running == true)
        {
            // 메뉴 출력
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
            System.out.print("선택 > ");
            String choice = sc.nextLine().trim();

            switch (choice)
            {
                case "1" :   // 이용자 등록
                    System.out.print("Enter the User's ID > ");
                    String newUserID = sc.nextLine().trim();
                    System.out.print("Enter the User's name > ");
                    String name = sc.nextLine().trim();

                    if (newUserID.equals("") || name.equals(""))
                    {
                        System.out.println("모든 칸을 입력하세요.");
                    }
                    else
                    {
                        System.out.println(lib.registerNewBorrower(newUserID, name));
                    }
                    break;

                case "2" :   // 도서 등록
                    System.out.print("Enter the Book ID > ");
                    String newBookID = sc.nextLine().trim();
                    System.out.print("Enter the Title > ");
                    String title = sc.nextLine().trim();
                    System.out.print("Enter the Author > ");
                    String author = sc.nextLine().trim();

                    if (newBookID.equals("") || title.equals("") || author.equals(""))
                    {
                        System.out.println("모든 칸을 입력하세요.");
                    }
                    else
                    {
                        System.out.println(lib.registerNewBook(newBookID, title, author));
                    }
                    break;

                case "3" :   // 대출
                    System.out.print("Enter the Book ID > ");
                    String borrowBookID = sc.nextLine().trim();
                    System.out.print("Enter the User's ID > ");
                    String borrowUserID = sc.nextLine().trim();

                    if (borrowBookID.equals("") || borrowUserID.equals(""))
                    {
                        System.out.println("모든 칸을 입력하세요.");
                    }
                    else
                    {
                        System.out.println(lib.borrowBook(borrowBookID, borrowUserID));
                    }
                    break;

                case "4" :   // 반납
                    System.out.print("Enter the Book ID > ");
                    String returnBookID = sc.nextLine().trim();

                    if (returnBookID.equals(""))
                    {
                        System.out.println("모든 칸을 입력하세요.");
                    }
                    else
                    {
                        System.out.println(lib.returnBook(returnBookID));
                    }
                    break;

                case "5" :   // 도서 검색 (빈 입력은 NewLibMS의 checkInput()이 확인한다)
                    System.out.print("Enter the Title or Author > ");
                    String keyword = sc.nextLine().trim();
                    System.out.println(lib.searchBook(keyword));
                    break;

                case "6" :   // 대출 가능 도서 목록
                    System.out.println(lib.displayBooksForLoan());
                    break;

                case "7" :   // 대출 중 도서 목록
                    System.out.println(lib.displayBooksOnLoan());
                    break;

                case "0" :   // 종료
                    System.out.println("프로그램을 종료합니다.");
                    running = false;
                    break;

                default :
                    System.out.println("잘못된 선택입니다. 0 ~ 7 사이의 번호를 입력하세요.");
                    break;
            }
        }
    }
}