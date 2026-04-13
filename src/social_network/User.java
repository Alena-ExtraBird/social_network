package social_network;

public class User {
    String username;
    int age;
    int friendsCount = 0;

    public void setUsername(String name) {
        this.username = name;
    }

    public String getUsername() {
        return username;
    }

    public void setAge (int userAge) {
        this.age = userAge;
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
