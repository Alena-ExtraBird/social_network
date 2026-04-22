package social_network;

public class Main {
    public static void main(String[] args) {
        User firstUser = new User("anna_cool", 22);

        String nickname1 = firstUser.getUsername();
        firstUser.getAge();

        firstUser.addFriend();
        firstUser.addFriend();
        firstUser.addFriend();
        firstUser.addFriend();
        firstUser.addFriend();

        firstUser.removeFriend();

        firstUser.printUserInfo();

        User secondUser = new User("petya_2009", 16);


        String nickname2 = secondUser.getUsername();
        secondUser.getAge();

        secondUser.addFriend();
        secondUser.addFriend();
        secondUser.addFriend();

        secondUser.printUserInfo();


    }
}
