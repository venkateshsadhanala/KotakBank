package com.example.KotakBank.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.KotakBank.dao.KotakEntity;
import com.example.KotakBank.repo.KotakRepo;

@Service
public class KotakBankImpl implements KotakService {

	@Autowired
	private KotakRepo kotakrepo;

	public KotakBankImpl(KotakRepo kotakrepo) {
		super();
		this.kotakrepo = kotakrepo;
	}

	@Override
	public KotakEntity createAccount(KotakEntity kotak) {
		KotakEntity entity = kotakrepo.save(kotak);
		return entity;
	}

	@Override
	public KotakEntity getById(Integer id) {
		Optional<KotakEntity> byId = kotakrepo.findById(id);
		if (byId.isEmpty()) {
			throw new RuntimeException("this account is empty");
		}
		KotakEntity kotakEntity = byId.get();
		return kotakEntity;
	}

	@Override
	public List<KotakEntity> getAll() {
		List<KotakEntity> all = kotakrepo.findAll();
		return all;
	}

	@Override
	public KotakEntity DeopositAccount(KotakEntity kotak, Integer id, Double amount) {
		Optional<KotakEntity> byId = kotakrepo.findById(id);
		if (byId.isEmpty()) {
			throw new RuntimeException("this account is empty");
		}
		KotakEntity kotakEntity = byId.get();
		Double amount2 = kotakEntity.getAmount() + amount;
		kotakEntity.setAmount(amount2);
		kotakrepo.save(kotakEntity);
		return kotakEntity;
	}

	@Override
	public KotakEntity withdrawAccount(KotakEntity kotak, Integer id, Double amount) {
		Optional<KotakEntity> byId = kotakrepo.findById(id);
		if(byId.isEmpty()) {
			throw new RuntimeException("this account is empty");
		}
		KotakEntity kotakEntity = byId.get();
		Double amount2 = kotakEntity.getAmount()-amount;
		kotakEntity.setAmount(amount2);
		kotakrepo.save(kotakEntity);
		return kotakEntity;
	}

	@Override
	public void deleteAccount(Integer id) {
		kotakrepo.deleteById(id);
	}

}
