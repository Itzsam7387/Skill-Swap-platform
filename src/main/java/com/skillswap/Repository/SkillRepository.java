package com.skillswap.Repository;


import com.skillswap.entity.Skills;
import com.skillswap.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SkillRepository extends JpaRepository<Skills, Long> {
    List<Skills> findByUser(User user);
}
