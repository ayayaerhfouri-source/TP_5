package TP5;
public class UserRepository extends Repository<User> {
    public void findByUsername(String username) {
        System.out.println("Recherche de l'utilisateur avec le nom : " + username);
    }
}
