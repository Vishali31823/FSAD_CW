package klu.SpringBoot_CRUD;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class Product_Service {
  
    private final Product_Repository pr;
    
      public Product_Service(Product_Repository product_rep) {
        this.pr = product_rep;
      }
      //create
      // add your products to get the data it has to be receive from the controller
      public Product addproduct(Product product) {
        return pr.save(product);
      }
      
      //retrieve
      public List<Product> getallproducts(){
        return pr.findAll();      
        }
      //retrieve by id
      public Product getproductbyid(Long id) {
        return pr.findById(id).orElse(null);
      }
      
   // UPDATE
      public Product updateProduct(Long id, Product product) {
          Product existing = pr.findById(id).orElse(null);
          if (existing != null) {
              existing.setName(product.getName());
              existing.setPrice(product.getPrice());
              
              return pr.save(existing);
          }
          return null;
      }
      
    //update by
      public int updateProductPriceByName(String name, Double price) { 
    	  return pr.updatePriceByName(price, name); 
    	  }

         
//Explained response entity
      
      //delete
      
      public void deletebyid(Long id) {
        pr.deleteById(id);
      }
      
      //countby
      public long countProductById(Long id) { 
      	return pr.countById(id); }   

      
      
}