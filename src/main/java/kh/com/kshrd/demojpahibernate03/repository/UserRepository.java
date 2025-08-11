package kh.com.kshrd.demojpahibernate03.repository;

import kh.com.kshrd.demojpahibernate03.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
