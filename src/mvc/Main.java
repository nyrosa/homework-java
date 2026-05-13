package mvc;

import mvc.model.User;
import mvc.model.UserDao;
import mvc.model.dto.UpdateRequestDto;
import mvc.model.dto.UserResponseDto;
import mvc.service.UserService;
import mvc.service.UserServiceImpl;

import java.util.List;
import java.util.Scanner;
import java.util.UUID;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    private static final UserService userService =
            new UserServiceImpl();

    private static final UserDao userDao =
            new UserDao();

    private static void thumbnail() {
        System.out.println("""
                ===== MIS =====
                1. Add new User
                2. Search User
                3. Update User
                4. Delete User
                5. List All Users
                0. Exit
                """);
    }

    private static int insertOption() {
        System.out.print("[*] Insert option: ");
        return Integer.parseInt(scanner.nextLine());
    }

    public static void main(String[] args) {

        while (true) {

            thumbnail();

            switch (insertOption()) {

                case 1 -> addUser();

                case 2 -> searchUser();

                case 3 -> updateUser();

                case 4 -> deleteUser();

                case 5 -> listAllUsers();

                case 0 -> {
                    System.out.println("Goodbye...");
                    System.exit(0);
                }

                default ->
                        System.out.println("Invalid option!");
            }
        }
    }

    private static void addUser() {

        System.out.print("Enter ID: ");
        Integer id = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Email: ");
        String email = scanner.nextLine();

        System.out.print("Enter Password: ");
        String password = scanner.nextLine();

        System.out.print("Enter Profile: ");
        String profile = scanner.nextLine();

        User user = User.builder()
                .id(id)
                .uuid(UUID.randomUUID().toString())
                .name(name)
                .email(email)
                .password(password)
                .profile(profile)
                .build();

        userDao.save(user);

        System.out.println("User added successfully!");
    }

    private static void searchUser() {

        System.out.print("Enter name to search: ");
        String name = scanner.nextLine();

        List<UserResponseDto> users =
                userService.searchUserByName(name);

        if(users.isEmpty()){
            System.out.println("No users found!");
            return;
        }

        users.forEach(System.out::println);
    }

    private static void updateUser() {

        System.out.print("Enter UUID: ");
        String uuid = scanner.nextLine();

        System.out.print("New Name: ");
        String name = scanner.nextLine();

        System.out.print("New Email: ");
        String email = scanner.nextLine();

        System.out.print("New Password: ");
        String password = scanner.nextLine();

        System.out.print("New Profile: ");
        String profile = scanner.nextLine();

        UpdateRequestDto dto =
                new UpdateRequestDto(
                        name,
                        email,
                        password,
                        profile
                );

        UserResponseDto updatedUser =
                userService.updateUserByUuid(uuid, dto);

        System.out.println("Updated Successfully!");
        System.out.println(updatedUser);
    }
    private static void deleteUser() {

        System.out.print("Enter UUID: ");
        String uuid = scanner.nextLine();

        int result =
                userService.deleteUserByUuid(uuid);

        if(result == 1){
            System.out.println("Deleted Successfully!");
        }
    }

    private static void listAllUsers() {

        List<UserResponseDto> users =
                userService.getAllUser();

        if(users.isEmpty()){
            System.out.println("No users available!");
            return;
        }

        users.forEach(System.out::println);
    }
}