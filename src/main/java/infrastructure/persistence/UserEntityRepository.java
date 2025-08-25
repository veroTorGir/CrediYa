package infrastructure.persistence;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;

public interface UserEntityRepository extends ReactiveCrudRepository <UserEntity, Long> {
    Mono<Boolean> existsByEmail(String email);
}
