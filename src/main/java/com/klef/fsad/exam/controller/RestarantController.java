package com.klef.fsad.exam.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klef.fsad.exam.model.Restaurant;
import com.klef.fsad.exam.service.RestaurantService;

@RestController
@RequestMapping("/resta")
public class RestarantController {
	@Autowired
	private RestaurantService restaServ;
	@PostMapping("/add")
	public Restaurant addRest(@RequestBody Restaurant r) {
		return restaServ.addRest(r);
	}
	@GetMapping("/getall")
	public List<Restaurant> getAll(){
		return restaServ.getAll();
	}
}
