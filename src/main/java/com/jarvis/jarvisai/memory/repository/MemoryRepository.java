package com.jarvis.jarvisai.memory.repository;


import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jarvis.jarvisai.memory.entity.Memory;

public interface MemoryRepository  extends JpaRepository<Memory, Long>{
	
	Optional<Memory> findByUserEmailAndMemoryKey(String userEmail ,  String memoryKey);
	
	List<Memory> findByUserEmail(String userEmail);
		
	
	

}
