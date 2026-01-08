package com.raz.razorpay.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.raz.razorpay.model.StudentOrder;
import com.raz.razorpay.repository.StudentOrderRepo;
import com.raz.razorpay.service.StudentService;
import com.razorpay.RazorpayException;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Controller
@Slf4j
@RequiredArgsConstructor
public class StudentController {

	private final StudentOrderRepo studentOrderRepo;

	private final StudentService studentService;

	@GetMapping({ "/", "/index" })
	public String init() {
		return "index"; // maps to templates/index.html
	}

	@PostMapping(value = "/create-order", produces = "application/json")
	@ResponseBody
	public ResponseEntity<StudentOrder> createOrder(@RequestBody StudentOrder order) throws RazorpayException {

		StudentOrder studentOrder = studentService.createOrder(order);

		return ResponseEntity.status(HttpStatus.OK).body(studentOrder);
	}

//	@PostMapping("/handle-payment")
//	public String handlePaymentCallback(@RequestBody Map<String, String> resPayload) {
//
//		StudentOrder studentOrder = studentService.updateOrder(resPayload);
//
//		log.info("studentOrder {}", studentOrder);
//		return "success";
//	}
	@PostMapping("/handle-payment")
	public String handlePaymentCallback(@RequestParam Map<String, String> resPayload) {

	    StudentOrder studentOrder = studentService.updateOrder(resPayload);

	    log.info("studentOrder {}", studentOrder);
	    return "success";   // maps to templates/success.html
	}


}
