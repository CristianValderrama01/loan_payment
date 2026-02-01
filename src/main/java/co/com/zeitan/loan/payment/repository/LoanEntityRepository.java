package co.com.zeitan.loan.payment.repository;

import co.com.zeitan.loan.payment.entity.LoanEntity;
import co.com.zeitan.loan.payment.enums.LoanStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LoanEntityRepository extends JpaRepository<LoanEntity, Long> {

    List<LoanEntity> findByCustomerId(Long customerId);
    List<LoanEntity> findByStatus(LoanStatus status);
}