package com.re.session8.service;

import com.re.session8.model.custom_exception.MarginViolationException;
import com.re.session8.model.dto.request.PlaceOrderRequest;
import com.re.session8.model.entity.StockOrder;
import com.re.session8.repository.StockOrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PlaceOrderServiceImpl
        implements PlaceOrderService {

    private final StockOrderRepository
            stockOrderRepository;

    @Override
    public String placeOrder(
            PlaceOrderRequest request
    ) {

        /*
         * Giá tham chiếu
         */
        double referencePrice = 100.0;

        /*
         * Biên độ 7%
         */
        double maxPrice =
                referencePrice * 1.07;

        double minPrice =
                referencePrice * 0.93;

        if (request.getPrice() > maxPrice
                || request.getPrice() < minPrice) {

            throw new MarginViolationException(
                    "Giá đặt vượt quá biên độ 7%"
            );
        }

        StockOrder order = new StockOrder();

        order.setStockCode(
                request.getStockCode()
        );

        order.setQuantity(
                request.getQuantity()
        );

        order.setPrice(
                request.getPrice()
        );

        order.setOrderType(
                request.getOrderType()
        );

        stockOrderRepository.save(order);

        return "Đặt lệnh thành công";
    }
}
