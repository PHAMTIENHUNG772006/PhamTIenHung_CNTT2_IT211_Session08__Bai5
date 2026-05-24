package com.re.session8.aspect;

import com.re.session8.model.custom_exception.MarketClosedException;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.time.LocalTime;


@Aspect
@Component
@Order(2)
public class TradingTimeAspect {

    @Before(
            "execution(* com.re.session8.service.*.*(..))"
    )
    public void validateTradingTime() {

        LocalTime now = LocalTime.now();

        LocalTime start =
                LocalTime.of(9,0);

        LocalTime end =
                LocalTime.of(15,0);

        if (now.isBefore(start)
                || now.isAfter(end)) {

            throw new MarketClosedException(
                    "Thị trường đã đóng cửa"
            );
        }
    }


}