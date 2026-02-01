package co.com.zeitan.loan.payment.repository;

import co.com.zeitan.loan.payment.entity.InstallmentEntity;
import co.com.zeitan.loan.payment.enums.InstallmentStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface InstallmentEntityRepository extends JpaRepository<InstallmentEntity, Long> {

    List<InstallmentEntity> findByLoanIdOrderByInstallmentNumberAsc(Long loanId);
    Optional<InstallmentEntity> findByLoanIdAndInstallmentNumber(Long loanId, Integer installmentNumber);
    List<InstallmentEntity> findByStatusAndDueDateBefore(InstallmentStatus status, LocalDate date);
}