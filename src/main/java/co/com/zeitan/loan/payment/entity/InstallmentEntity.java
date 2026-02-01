package co.com.zeitan.loan.payment.entity;

import co.com.zeitan.loan.payment.enums.InstallmentStatus;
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
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "installment")
public class InstallmentEntity extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "loan_id", nullable = false)
    private LoanEntity loan;

    @Column(name = "installment_number", nullable = false)
    private Integer installmentNumber;

    @Column(name = "due_date", nullable = false)
    private LocalDate dueDate;

    @Column(name = "scheduled_principal", nullable = false, precision = 18, scale = 2)
    private BigDecimal scheduledPrincipal;

    @Column(name = "scheduled_interest", nullable = false, precision = 18, scale = 2)
    private BigDecimal scheduledInterest;

    @Column(name = "scheduled_penalty", nullable = false, precision = 18, scale = 2)
    private BigDecimal scheduledPenalty;

    @Column(name = "scheduled_total", nullable = false, precision = 18, scale = 2)
    private BigDecimal scheduledTotal;

    @Column(name = "paid_principal", nullable = false, precision = 18, scale = 2)
    private BigDecimal paidPrincipal;

    @Column(name = "paid_interest", nullable = false, precision = 18, scale = 2)
    private BigDecimal paidInterest;

    @Column(name = "paid_penalty", nullable = false, precision = 18, scale = 2)
    private BigDecimal paidPenalty;

    @Column(name = "paid_total", nullable = false, precision = 18, scale = 2)
    private BigDecimal paidTotal;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 12)
    private InstallmentStatus status;

    @Column(name = "paid_off_date")
    private LocalDate paidOffDate;

}