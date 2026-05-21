package com.example.session07_it211_bai5.aspect;

import com.example.session07_it211_bai5.exception.HighRiskException;
import com.example.session07_it211_bai5.exception.InvalidAddressException;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class TransactionMonitorAspect {

    @Before("execution(* com.example.aopdemo.service.TransactionService.performTransaction(..))")
    public void monitorAndValidate(JoinPoint joinPoint) {
        Object[] args = joinPoint.getArgs();
        String walletAddress = (String) args[0];
        double amount = (Double) args[1];
        if (amount <= 0) {
            throw new IllegalArgumentException("Số tiền gửi không được là số âm ");
        }

        if (walletAddress == null || walletAddress.length() < 5) {
            throw new InvalidAddressException("Địa chỉ ví nhận phải có độ dài từ 5 ký tự trở lên!");
        }

        if (amount > 10000) {
            System.out.println("Phát hiện giao dịch lớn " + amount + " cần duyệt thủ công!");
            throw new HighRiskException("Giao dịch vượt quá 10,000 cần quản tị viên duyệt");
        }
    }
}