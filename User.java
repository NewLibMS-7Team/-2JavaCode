import java.util.ArrayList;

/**
 * A registered library user who can borrow books.
 * A user can have fewer than 3 books on loan at the same time.
 */
public class User {
    private String name;
    private String userID;
    private ArrayList<Loan> loans;   // current loans

    /**
     * Creates a new user with no loans.
     * @param name    name of the user
     * @param userID  student / user ID of the user
     */
    public User(String name, String userID) {
        this.name = name;
        this.userID = userID;
        this.loans = new ArrayList<Loan>();
    }

    /**
     * Builds a one-line description of this user.
     * @return e.g. "[S001] Elius (대출 중: 1권)"
     */
    public String display() {
        return "[" + userID + "] " + name + " (대출 중: " + loans.size() + "권)";
    }

    /**
     * Checks whether this user can borrow another book.
     * @return true if the user has fewer than 3 current loans
     */
    public boolean checkUser() {
        return loans.size() < 3;
    }

    /**
     * Adds a new loan to this user's current loans.
     * Called from the Loan constructor.
     * @param loan  the new loan
     */
    public void link(Loan loan) {
        loans.add(loan);
    }

    /**
     * Removes a loan from this user's current loans.
     * Called from NewLibMS.returnOneBook() when the book is returned.
     * @param loan  the loan to remove
     */
    public void unlink(Loan loan) {
        loans.remove(loan);
    }

    /**
     * @return the user ID of this user
     */
    public String getUserID() {
        return userID;
    }
}