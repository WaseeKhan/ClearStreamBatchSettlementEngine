package com.clearstream.eod_service.repository;

import com.clearstream.eod_service.entity.ChequeTransaction;
import com.clearstream.eod_service.entity.Status;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface ChequeRepository extends JpaRepository<ChequeTransaction, Long> {

    List<ChequeTransaction> findByStatusAndClearingDate(
            Status status,
            LocalDate clearingDate);
}