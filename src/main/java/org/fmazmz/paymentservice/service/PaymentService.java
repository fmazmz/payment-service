package org.fmazmz.paymentservice.service;

import lombok.RequiredArgsConstructor;
import org.fmazmz.paymentservice.dto.BalanceTransferRequest;
import org.fmazmz.paymentservice.model.Transaction;
import org.fmazmz.paymentservice.model.TransactionStatus;
import org.fmazmz.paymentservice.model.User;
import org.fmazmz.paymentservice.repository.TransactionRepository;
import org.fmazmz.paymentservice.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class PaymentService {
    private final TransactionRepository transactionRepository;
    private final UserRepository userRepository;

    @Transactional
    public Transaction transfer(BalanceTransferRequest req) {
        User sender;
        User receiver;

        if (req.senderId().compareTo(req.receiverId()) < 0) {
            sender = userRepository.findByIdForUpdate(req.senderId())
                    .orElseThrow(() -> new IllegalArgumentException("User not found: " + req.senderId()));
            receiver = userRepository.findByIdForUpdate(req.receiverId())
                    .orElseThrow(() -> new IllegalArgumentException("User not found: " + req.receiverId()));
        } else {
            receiver = userRepository.findByIdForUpdate(req.receiverId())
                    .orElseThrow(() -> new IllegalArgumentException("User not found: " + req.receiverId()));
            sender = userRepository.findByIdForUpdate(req.senderId())
                    .orElseThrow(() -> new IllegalArgumentException("User not found: " + req.senderId()));
        }

        Transaction transaction = new Transaction();
        transaction.setSender(sender);
        transaction.setReceiver(receiver);
        transaction.setStatus(TransactionStatus.PENDING);

        if (sender.getBalance().compareTo(req.amount()) < 0) {
            transaction.setStatus(TransactionStatus.FAILED);
            transactionRepository.save(transaction);
            throw new IllegalStateException("Insufficient funds.");
        }

        sender.setBalance(sender.getBalance().subtract(req.amount()));
        receiver.setBalance(receiver.getBalance().add(req.amount()));

        userRepository.save(sender);
        userRepository.save(receiver);

        transaction.setAmount(req.amount());
        transaction.setStatus(TransactionStatus.COMPLETED);

        transactionRepository.save(transaction);

        return transaction;
    }
}
