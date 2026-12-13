import java.util.ArrayList;

/**
 * 등록된 이용자를 저장한다.
 *
 * @author (7팀)
 * @version (2026-12-10)
 */
public class UserDB {
    private ArrayList<User> users = new ArrayList<User>();

    /**
     * 이용자 ID로 이용자를 찾는다.
     * @param userID 찾을 이용자 ID
     * @return 일치하는 이용자 또는 등록되어 있지 않으면 null
     */
    public User searchID(String userID) {
        for (User u : users) {
            if (u.getUserID().equals(userID)) {
                return u;
            }
        }
        return null;
    }

    /**
     * 새 이용자를 데이터베이스에 추가한다.
     * @param user  저장할 이용자
     */
    public void save(User user) {
        users.add(user);
    }
}