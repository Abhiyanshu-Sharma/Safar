package com.safar.entities;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.safar.entities.enums.Status;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class User {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Long userId;
	
	@Column(name = "name", length = 50, nullable = false)
    private String name;
	
	@Column(name = "email", length = 256, nullable = false, unique = true)
    private String email;
	
	@Column(name = "password", length = 256, nullable = false)
    private String password;
	
	@Column(name = "phone", length = 10, nullable = false, unique = true)
    private String phone;
	
	@Column(name = "alternate_number", length = 10)
    private String alternateNumber;
	
	@ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "city_id", nullable = false)
    private City city;
	
	@Column(name = "verification_code", length = 256)
    private String verificationCode;
	
	@Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private Status status = Status.INACTIVE;
	
	@Column(name = "profile_picture", columnDefinition = "TEXT")
    private String profilePicture;

    @Column(name = "gender", length = 10)
    private String gender;

    @Column(name = "dob")
    private LocalDate dob;

    @Column(name = "address", columnDefinition = "TEXT")
    private String address;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;
}
