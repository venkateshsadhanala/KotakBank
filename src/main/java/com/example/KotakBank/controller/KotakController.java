package com.example.KotakBank.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.KotakBank.dao.KotakEntity;
import com.example.KotakBank.service.KotakBankImpl;

@RestController
@RequestMapping("/kotak")
public class KotakController {
	
	@Autowired
	private KotakBankImpl impl;

	@PostMapping("post")
	public ResponseEntity<KotakEntity> createAccount (@RequestBody KotakEntity kotak){
		KotakEntity account = impl.createAccount(kotak);
		return new ResponseEntity<KotakEntity>(account,HttpStatus.OK);
	}
	@GetMapping("/getting/{id}")
	public ResponseEntity<KotakEntity> getById (@PathVariable Integer id){
		KotakEntity byId = impl.getById(id);
		return new ResponseEntity<KotakEntity>(byId,HttpStatus.OK);
	}
	@GetMapping("/getAll")
	public ResponseEntity< List<KotakEntity>> getAll(){
		List<KotakEntity> all = impl.getAll();
		return new ResponseEntity<List<KotakEntity>>(all,HttpStatus.OK); 
	}
	@PutMapping("/deposit/{id}/{amount}")
	public ResponseEntity<KotakEntity> DeopositAccount(@RequestBody KotakEntity kotak,@PathVariable Integer id,@PathVariable Double amount){
		KotakEntity deopositAccount = impl.DeopositAccount(kotak, id, amount);
		return new ResponseEntity<KotakEntity>(deopositAccount,HttpStatus.OK);
	}
	@PutMapping("/withdraw/{id}/{amount}")
	public ResponseEntity<KotakEntity> withdrawAccount(@RequestBody KotakEntity kotak,@PathVariable Integer id,@PathVariable Double amount){
		KotakEntity withdrawAccount = impl.withdrawAccount(kotak, id, amount);
		return new ResponseEntity<KotakEntity>(withdrawAccount,HttpStatus.OK);
	}
	@DeleteMapping("/delete/{id}")
	public  void deleteAccount(@PathVariable Integer id) {
		impl.deleteAccount(id);
	}
}
