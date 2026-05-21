package com.example.session07_it211_bai5.service;


import org.springframework.stereotype.Service;

@Service
public class TransactionService {

    public String performTransaction(String walletAddress, double amount) {
        System.out.println("SERVICE: Dang cap nhat so du cho vi " + walletAddress + " voi so tien: " + amount + " USD");
        return "Giao dịch thành công";
    }
}