package com.skillswap.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;
    private String email;
    private String password;

    @Enumerated(EnumType.STRING)
    private Role role;

    private int barterCredits = 0;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Skills> skills;

    @OneToMany(mappedBy = "requester")
    private List<SessionRequest> sentRequests;

    @OneToMany(mappedBy = "receiver")
    private List<SessionRequest> receivedRequests;

    @OneToMany(mappedBy = "reviewer")
    private List<Review> reviewsGiven;

    @OneToMany(mappedBy = "reviewedUser")
    private List<Review> reviewsReceived;
}
