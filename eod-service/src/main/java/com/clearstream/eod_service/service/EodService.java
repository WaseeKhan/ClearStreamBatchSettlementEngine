package com.clearstream.eod_service.service;

import com.clearstream.eod_service.entity.ChequeTransaction;
import com.clearstream.eod_service.entity.Status;
import com.clearstream.eod_service.repository.ChequeRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class EodService {

    private final ChequeRepository repository;

    public EodService(ChequeRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public void runEod() {

        System.out.println("Starting EOD processing...");

        List<ChequeTransaction> cheques =
                repository.findByStatusAndClearingDate(
                        Status.PENDING,
                        LocalDate.now());

        for (ChequeTransaction cheque : cheques) {

            cheque.setStatus(Status.PROCESSING);

            try {
                // Simulated business rule
                if (cheque.getAmount()
                        .compareTo(BigDecimal.valueOf(10000)) < 0) {

                    cheque.setStatus(Status.CLEARED);
                } else {
                    cheque.setStatus(Status.REJECTED);
                    cheque.setFailureReason("Amount exceeds clearing limit");
                }

                cheque.setProcessedAt(LocalDateTime.now());

            } catch (Exception e) {
                cheque.setStatus(Status.REJECTED);
                cheque.setFailureReason("System error");
            }
        }

        System.out.println("EOD completed.");
    }
}