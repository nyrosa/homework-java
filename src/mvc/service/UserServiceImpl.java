package mvc.service;

import mvc.model.User;
import mvc.model.UserDao;
import mvc.model.dto.CreateUserDto;
import mvc.model.dto.UpdateRequestDto;
import mvc.model.dto.UserResponseDto;

import java.util.List;
import java.util.Random;
import java.util.UUID;

public class UserServiceImpl implements UserService {

    private final UserDao userDao = new UserDao();

    @Override
    public UserResponseDto createUser(CreateUserDto dto) {

        User user = User.builder()
                .id(new Random().nextInt(100000))
                .uuid(UUID.randomUUID().toString())
                .name(dto.name())
                .email(dto.email())
                .password(dto.password())
                .profile("default.png")
                .build();

        userDao.save(user);

        return map(user);
    }

    @Override
    public List<UserResponseDto> getAllUser() {
        return userDao.findAll().stream()
                .map(this::map)
                .toList();
    }

    @Override
    public UserResponseDto getUserByUuid(String uuid) {
        return map(userDao.findByUuid(uuid));
    }

    @Override
    public UserResponseDto updateUserByUuid(String uuid, UpdateRequestDto dto) {

        User user = userDao.findByUuid(uuid);

        user.setName(dto.name());
        user.setEmail(dto.email());
        user.setPassword(dto.password());
        user.setProfile(dto.profile());

        return map(user);
    }

    @Override
    public int deleteUserByUuid(String uuid) {
        return userDao.delete(uuid);
    }

    @Override
    public List<UserResponseDto> searchUserByName(String name) {
        return userDao.searchByName(name)
                .stream()
                .map(this::map)
                .toList();
    }

    private UserResponseDto map(User user) {
        return new UserResponseDto(
                user.getUuid(),
                user.getName(),
                user.getEmail(),
                user.getProfile()
        );
    }
}