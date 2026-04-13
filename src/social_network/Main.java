package social_network;

public class Main {
    public static void main(String[] args) {
        User firstUser = new User();
        firstUser.setUsername("anna_cool");
        firstUser.setAge(22);

        String nickname1 = firstUser.getUsername();
        firstUser.getAge();

        firstUser.addFriend();
        firstUser.addFriend();
        firstUser.addFriend();
        firstUser.addFriend();
        firstUser.addFriend();

        firstUser.removeFriend();

        firstUser.printUserInfo();

        User secondUser = new User();
        secondUser.setUsername("petya_2009");
        secondUser.setAge(15);

        String nickname2 = secondUser.getUsername();
        secondUser.getAge();

        secondUser.addFriend();
        secondUser.addFriend();
        secondUser.addFriend();

        secondUser.printUserInfo();


    }
}
