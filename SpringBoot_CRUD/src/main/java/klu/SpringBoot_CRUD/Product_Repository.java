package klu.SpringBoot_CRUD;
//connected to database

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

public interface Product_Repository extends JpaRepository<Product, Long>{  //jpa right click which comes from spring data jpa dependency,T-table name,ID-primary key
	//for update by
		@Modifying 
		@Transactional
		@Query("UPDATE Product p SET p.price = :price WHERE p.name = :name")
		int updatePriceByName(@Param("price") Double price, @Param("name") String name);


	//for countby
		long countById(Long id);


}
