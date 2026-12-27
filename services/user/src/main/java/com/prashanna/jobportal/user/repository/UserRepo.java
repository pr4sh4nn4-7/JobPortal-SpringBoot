package com.prashanna.jobportal.user.repository;

import java.time.LocalDateTime;
import java.util.Optional;

import com.prashanna.commonLib.domain.UserStatus;
import com.prashanna.jobportal.user.modal.User;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface UserRepo extends JpaRepository<User, String> {

    Optional<User> findByEmailIgnoreCase(String email);

    boolean existsByEmailIgnoreCase(String email);

    @Modifying
    @Query("""
                UPDATE User u
                SET u.deletedAt = :now,
                    u.status = :status
                WHERE u.id = :userId
                  AND             u.status = :active

            """)
    int deleteByUserIdAndUpdateDeletedAt(@Param("userId") String userId, @Param("now") LocalDateTime now,
            @Param("status") UserStatus delstatus, @Param("active") UserStatus active);

    @Modifying
    @Query("""
                        UPDATE User u
                        SET u.status= :status,
                u.suspendedAt = :time
                    WHERE u.id = :id &&
            u.status = :active

                        """)
    int suspendByuserId(@Param("id") String id, @Param("status") UserStatus status, @Param("time") LocalDateTime time,
            @Param("active") UserStatus active);

}
