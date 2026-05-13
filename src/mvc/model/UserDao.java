package mvc.model;

import java.util.List;

public class UserDao {

    public List<User> findAll() {
        return UserDatabase.users;
    }

    public User findByUuid(String uuid) {
        return UserDatabase.users.stream()
                .filter(u -> u.getUuid().equals(uuid))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public User save(User user) {
        UserDatabase.users.add(user);
        return user;
    }

    public User update(User updatedUser) {
        User existing = findByUuid(updatedUser.getUuid());

        existing.setName(updatedUser.getName());
        existing.setEmail(updatedUser.getEmail());
        existing.setPassword(updatedUser.getPassword());
        existing.setProfile(updatedUser.getProfile());

        return existing;
    }

    public int delete(String uuid) {
        User user = findByUuid(uuid);
        UserDatabase.users.remove(user);
        return 1;
    }

    public List<User> searchByName(String name) {
        return UserDatabase.users.stream()
                .filter(u -> u.getName().toLowerCase().contains(name.toLowerCase()))
                .toList();
    }
}