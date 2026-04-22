package social_network;

public class User {
    private String username;
    private int age;
    private int friendsCount = 0;

    public User(String username, int age) {
        this.username = username;
        this.age = age;
        this.friendsCount = 0;
    }

    public String getUsername() {
        return username;
    }
    public int getAge () {
        return age;
    }

    public void addFriend() {
        friendsCount++;
    }

    public void removeFriend() {
        if (friendsCount > 0) {
            friendsCount--;
        } else {
            System.out.println("Ошибка: у пользователя и так 0 друзей");
        }

    }

    public int getFriendsCount() {
        return friendsCount;
    }

    public boolean isAdult() {
        if (age >= 18) {
            return true;
        } else {
            return false;
        }
    }
    public void printUserInfo() {
        System.out.println("Пользователь: " + username +
                "\nВозраст: " + age +
                "\nДрузей: " + friendsCount +
                "\nСовершеннолетний: " + (isAdult() ? "да" : "нет") + "\n");
    }

}
