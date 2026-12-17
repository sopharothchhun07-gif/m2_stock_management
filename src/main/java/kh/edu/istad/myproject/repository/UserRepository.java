//
//package kh.edu.istad.myproject.repository;
//
//import kh.edu.istad.myproject.model.User;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.Query;
//
//import java.util.List;
//import java.util.Optional;
//import java.util.UUID;
//
//public interface UserRepository extends JpaRepository<User, UUID> {
//
//    // Native SQL Query vs JPQL
//    @Query(
//            value = """
//            SELECT EXISTS(
//                SELECT u.id, u.username
//                FROM User AS u
//                WHERE u.username = ?1
//            )
//            """,
//            nativeQuery = false
//    )
//    boolean checkUsername(String username);
//
//    Optional<User> findByUserName(String username);
//
//    Optional<User> findByNameAndIsActive(
//            String name,
//            Boolean isActive
//    );
//
//    List<User> findByIsActive(Boolean isActive);
//}
//
//


package kh.edu.istad.myproject.repository;

import kh.edu.istad.myproject.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {

    // Native SQL Query vs JPQL
    @Query(
            value = """
            SELECT EXISTS(
                SELECT u.id, u.username
                FROM User AS u
                WHERE u.username = ?1
            )
            """,
            nativeQuery = false
    )
    boolean checkUsername(String username);

}

