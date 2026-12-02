
package com.hulkhiretech.payment.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.NoArgsConstructor;

import org.hibernate.annotations.Generated;
import org.hibernate.generator.EventType;

import java.time.LocalDateTime;

@Entity
@Table(
    name = "merchant_payment_requests",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uk_merchant_txn_reference",
            columnNames = "merchant_txn_reference"
        )
    }
)
@Getter
@Setter
@ToString 
@NoArgsConstructor
public class MerchantPaymentRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "end_user_id", length = 100)
    private String endUserId;

    @Column(name = "merchant_txn_reference", length = 100, nullable = false, unique = true)
    private String merchantTxnReference;

    @Column(name = "transaction_request", columnDefinition = "TEXT")
    private String transactionRequest;

    @Column(
        name = "created_at",
        insertable = false,
        updatable = false
    )
    private LocalDateTime createdAt;

    @Column(
        name = "updated_at",
        insertable = false,
        updatable = false
    )
    private LocalDateTime updatedAt;
}
