package TP5;

public class MainEX10 {
    public static void main(String[] args) {
        User user = new User("AYA", "ayayarhfouri@gmail.com");
        UserRepository userRepository = new UserRepository();
        userRepository.save(user);
        userRepository.findByUsername("AYA");
    }
}