package klu.SpringBoot_CRUD;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController // if html we have to use the @controller
@RequestMapping("/product")
public class Product_Controller {
  
  private final Product_Service ps; // ps=product service
  
  public Product_Controller(Product_Service product_ser) {
    this.ps = product_ser;
    
  }
      
  
  
  // create method of the end point
  @PostMapping("/add") 
  public Product addproduct(@RequestBody Product product) {
     return ps.addproduct(product);
  }
  
  @GetMapping("/display")
  public List<Product> getallproduct(){
    return ps.getallproducts();
  }
  @GetMapping("byid/{id}")   //if product not exist it will be blank page
  public Product getbyid(@PathVariable Long id) {
    return ps.getproductbyid(id);
  }
  
  // UPDATE Product
    @PutMapping("update/{id}")
    public Product updateProduct(@PathVariable Long id,
                                 @RequestBody Product product) {
        return ps.updateProduct(id, product);
    }
    
 // UPDATE BY (price by name) 
    @PutMapping("/updatePrice/{name}/{price}") 
    public String updatePrice(@PathVariable String name, @PathVariable Double price) 
    { 
    	int updated = ps.updateProductPriceByName(name, price); 
    	return updated > 0 ? "Price updated successfully" : "No product found with given name"; 
    }

    
    //delete
    @DeleteMapping("/del/{id}")
    public String deletebyid(@PathVariable Long id) {
      ps.deletebyid(id);
      return ("product deleted successfully");
    }
  
    // COUNT BY id 
    @GetMapping("/countById/{id}") 
    public ResponseEntity<Long> countById(@PathVariable Long id) { 
    	long count = ps.countProductById(id); 
    	if (count > 0) { 
    		return ResponseEntity.ok(count); 
    	} 
    	else { 
    		return ResponseEntity.status(HttpStatus.NOT_FOUND) .body(count); 
    	} 
    }



  
}