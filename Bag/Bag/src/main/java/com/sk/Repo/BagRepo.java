package com.sk.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sk.Entity.Bag;

public interface BagRepo extends JpaRepository<Bag, Integer> {

	Bag save(Bag bag);
}
