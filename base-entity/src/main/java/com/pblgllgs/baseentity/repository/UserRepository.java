package com.pblgllgs.baseentity.repository;

import com.pblgllgs.baseentity.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {
}
