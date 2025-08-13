package com.skillswap.Repository;

import com.skillswap.entity.SessionRequest;
import com.skillswap.entity.Status;
import com.skillswap.entity.User;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SessionRequestRepository extends JpaRepository<SessionRequest, Long> {
    List<SessionRequest> findByRequester(User requester);
    List<SessionRequest> findByReceiver(User receiver);
    List<SessionRequest> findByStatus(Status status);
}
