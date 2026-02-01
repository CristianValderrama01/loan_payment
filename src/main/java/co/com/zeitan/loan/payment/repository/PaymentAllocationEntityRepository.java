package co.com.zeitan.loan.payment.repository;

import co.com.zeitan.loan.payment.entity.PaymentAllocationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PaymentAllocationEntityRepository extends JpaRepository<PaymentAllocationEntity, Long> {

    List<PaymentAllocationEntity> findByPaymentId(Long paymentId);
    List<PaymentAllocationEntity> findByInstallmentId(Long installmentId);
}