package com.raz.razorpay.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.raz.razorpay.model.StudentOrder;

public interface StudentOrderRepo extends JpaRepository<StudentOrder, Integer>{

	StudentOrder findByRazorpayOrderId(String razorpayOrderId);

}
