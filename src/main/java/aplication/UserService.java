package aplication;

import domain.model.User;
import domain.repository.UserRepository;
import infrastructure.mapper.UserMapper;
import infrastructure.persistence.UserEntityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class UserService implements UserRepository {

    private final UserEntityRepository userEntityRepository;

    public UserService(UserEntityRepository userEntityRepository) {
        this.userEntityRepository = userEntityRepository;
    }


    @Override
    public Mono<User> save(User user) {
        return userEntityRepository.save(UserMapper.toEntity(user))
                .map(UserMapper::toDomain);
    }

    @Override
    public Mono<Boolean> existsByEmail(String email) {
        return userEntityRepository.existsByEmail(email);
    }
}
