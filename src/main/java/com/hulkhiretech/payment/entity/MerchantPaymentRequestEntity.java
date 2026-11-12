package com.hulkhiretech.payment.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Entity
@Table(name = "merchant_payment_requests", schema = "validations", uniqueConstraints = {
        @UniqueConstraint(name = "uk_merchant_txn_reference", columnNames = "merchant_txn_reference")
})

@Getter 
@Setter 
public class MerchantPaymentRequestEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "end_user_id", length = 100)
    private String endUserId;

    @Column(name = "merchant_txn_reference", nullable = false, length = 100)
    private String merchantTxnReference;

    @Column(name = "transaction_request", columnDefinition = "TEXT")
    private String transactionRequest;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false, columnDefinition = "TIMESTAMP(2) DEFAULT CURRENT_TIMESTAMP(2)")
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false, columnDefinition = "TIMESTAMP(2) DEFAULT CURRENT_TIMESTAMP(2) ON UPDATE CURRENT_TIMESTAMP(2)")
    private LocalDateTime updatedAt;
}