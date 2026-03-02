package com.novus.digitalwallet.repository;

import com.novus.digitalwallet.entity.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

// TODO: Annotate this interface to mark it as a Repository component
@Repository
// TODO: Extend the JpaRepository interface.
// Challenge: Specify 'AppUser' as the entity type and 'Long' as the ID type inside
public interface UserRepository extends JpaRepository<AppUser, Long> {

    // TODO: Write a Derived Query method to find a user by their 'username'.
    // Challenge: Use 'Optional' as the return type (to handle cases where the user doesn't exist).
    // Hint: The method name must follow the pattern 'findBy' + FieldName

    Optional<AppUser> findByUsername(String username);
}



