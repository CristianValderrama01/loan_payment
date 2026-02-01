package co.com.zeitan.loan.payment.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Table(name = "payment_allocation")
public class PaymentAllocationEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "payment_id", nullable = false)
    private PaymentEntity payment;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "installment_id", nullable = false)
    private InstallmentEntity installment;

    @Column(name = "to_principal", nullable = false, precision = 18, scale = 2)
    private BigDecimal toPrincipal;

    @Column(name = "to_interest", nullable = false, precision = 18, scale = 2)
    private BigDecimal toInterest;

    @Column(name = "to_penalty", nullable = false, precision = 18, scale = 2)
    private BigDecimal toPenalty;

    @Column(name = "total", nullable = false, precision = 18, scale = 2)
    private BigDecimal total;

}