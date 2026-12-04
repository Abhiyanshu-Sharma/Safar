package com.safar.entities;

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
@Table(name = "operators")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Operator {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "operator_id")
    private Integer operatorId;
	
	@ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
	
	@Column(name = "name", length = 50, nullable = false)
    private String name;
	
	@Column(name = "email", length = 256, nullable = false, unique = true)
    private String email;
	
	@Column(name = "password", length = 256, nullable = false)
    private String password;
	
	@Column(name = "phone", length = 15, nullable = false, unique = true)
    private String phone;
	
	@Column(name = "alternate_number", length = 15)
    private String alternateNumber;
	
	@Column(name = "gst_number", length = 20, nullable = false, unique = true)
    private String gstNumber;
	
	@Column(name = "document_path", columnDefinition = "TEXT", nullable = false)
    private String documentPath;
	
	@Column(name = "description", columnDefinition = "TEXT", nullable = false)
    private String description;
	
	@Column(name = "website", columnDefinition = "TEXT", nullable = false)
    private String website;
	
	@Column(name = "verification_code", length = 256)
    private String verificationCode;
	
	@Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private Status status = Status.INACTIVE;
	
	@Column(name = "address", columnDefinition = "TEXT", nullable = false)
    private String address;
	
	@CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
	
	@UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;
	
	@Column(name = "logo", columnDefinition = "TEXT", nullable = false)
    private String logo;
	
	@Column(name = "banner", columnDefinition = "TEXT", nullable = false)
    private String banner;
}
