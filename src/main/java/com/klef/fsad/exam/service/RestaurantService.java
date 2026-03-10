package com.klef.fsad.exam.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.model.Restaurant;
import com.klef.fsad.exam.repo.RestaurantRepository;

@Service
public class RestaurantService {
	@Autowired
	private RestaurantRepository restarepo;
	public Restaurant addRest(Restaurant r) {
		return restarepo.save(r);
	}
	public List<Restaurant> getAll(){
		return restarepo.findAll();
	}
}
