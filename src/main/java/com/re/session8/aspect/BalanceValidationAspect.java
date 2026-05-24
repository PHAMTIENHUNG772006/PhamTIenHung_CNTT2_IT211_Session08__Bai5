package com.re.session8.aspect;


import com.re.session8.model.custom_exception.InsufficientFundsException;
import com.re.session8.model.dto.request.PlaceOrderRequest;
import com.re.session8.model.entity.AccountBalance;
import com.re.session8.repository.AccountBalanceRepository;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;


@Aspect
@Component
@Order(3)
@RequiredArgsConstructor
public class BalanceValidationAspect {

    private final AccountBalanceRepository
            accountBalanceRepository;

    @Before(
            "execution(* com.re.session8.service.*.*(..))"
    )
    public void validateBalance(
            JoinPoint joinPoint
    ) {

        Object[] args =
                joinPoint.getArgs();

        PlaceOrderRequest request =
                (PlaceOrderRequest) args[0];

        ServletRequestAttributes attr =
                (ServletRequestAttributes)
                        RequestContextHolder
                                .getRequestAttributes();

        String username =
                attr.getRequest()
                        .getHeader("X-User");

        AccountBalance balance =
                accountBalanceRepository
                        .findById(username)
                        .orElseThrow(() ->
                                new InsufficientFundsException(
                                        "Không tìm thấy tài khoản"
                                )
                        );

        double total =
                request.getQuantity()
                        * request.getPrice();

        if (balance.getCashAvailable()
                < total) {

            throw new InsufficientFundsException(
                    "Không đủ số dư để đặt lệnh"
            );
        }
    }
}