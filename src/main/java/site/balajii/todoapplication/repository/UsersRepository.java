package site.balajii.todoapplication.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import site.balajii.todoapplication.models.UserModel;

import java.util.Optional;

public interface UsersRepository extends JpaRepository<UserModel, Integer> {

    Optional<UserModel> findByEmail(String email);


}
