package org.fmazmz.paymentservice.repository;

import org.fmazmz.paymentservice.model.Transaction;
import org.fmazmz.paymentservice.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, UUID> {
    List<Transaction> findBySender(User sender);
    List<Transaction> findByReceiver(User receiver);
}