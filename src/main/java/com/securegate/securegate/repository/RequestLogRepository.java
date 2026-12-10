package com.securegate.securegate.repository;

import com.securegate.securegate.model.RequestLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RequestLogRepository
        extends JpaRepository<RequestLog, Long> {

    long countByRequestStatus(String requestStatus);

    List<RequestLog> findTop50ByOrderByTimestampDesc();
}
