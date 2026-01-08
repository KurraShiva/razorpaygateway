package com.raz.razorpay.service;

import java.util.Map;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.raz.razorpay.model.StudentOrder;
import com.raz.razorpay.repository.StudentOrderRepo;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class StudentService {

    private final StudentOrderRepo studentOrderRepo;

    @Value("${razorpay.key.id}")
    private String razorPayKey;

    @Value("${razorpay.secret.key}")
    private String razorPaySecret;

    /**
     * Create Razorpay Order and save in DB
     */
    public StudentOrder createOrder(StudentOrder order) throws RazorpayException {

        RazorpayClient client = new RazorpayClient(razorPayKey, razorPaySecret);

        JSONObject options = new JSONObject();
        options.put("amount", order.getAmount() * 100); // amount in paise
        options.put("currency", "INR");
        options.put("receipt", order.getEmail());

        Order razorpayOrder = client.orders.create(options);
        log.info("Razorpay Order Created: {}", razorpayOrder);

        order.setRazorpayOrderId(razorpayOrder.get("id"));
        order.setOrderStatus(razorpayOrder.get("status"));

        return studentOrderRepo.save(order);
    }

    /**
     * Update Order after successful payment
     */
    public StudentOrder updateOrder(Map<String, String> responsePayload) {

        String razorpayOrderId = responsePayload.get("razorpay_order_id");

        StudentOrder order = studentOrderRepo
                .findByRazorpayOrderId(razorpayOrderId);

        order.setOrderStatus("PAYMENT_COMPLETED");

        return studentOrderRepo.save(order);
    }
}
