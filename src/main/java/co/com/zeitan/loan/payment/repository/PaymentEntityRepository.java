package co.com.zeitan.loan.payment.repository;

import co.com.zeitan.loan.payment.entity.PaymentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PaymentEntityRepository extends JpaRepository<PaymentEntity, Long> {

    List<PaymentEntity> findByLoanIdOrderByPaymentDateDesc(Long loanId);
}