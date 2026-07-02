package com.example.KotakBank.service;

import java.util.List;

import com.example.KotakBank.dao.KotakEntity;

public interface KotakService {

	public KotakEntity createAccount (KotakEntity kotak);
	
	public KotakEntity getById (Integer id);
	
	public List<KotakEntity> getAll();
	
	public KotakEntity DeopositAccount(KotakEntity kotak,Integer id, Double amount);
	
	public KotakEntity withdrawAccount(KotakEntity kotak,Integer id, Double amount);
	
	public void deleteAccount(Integer id);
}
