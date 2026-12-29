package com.example.catalog;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
@RestController @RequestMapping("/api/products") @CrossOrigin(origins="http://localhost:5173")
public class ProductController {
 private final ProductRepository repo;
 public ProductController(ProductRepository repo){this.repo=repo;}
 @GetMapping public List<Product> all(@RequestParam(required=false) String search){
  if(search==null || search.isBlank()) return repo.findAll();
  return repo.findByNameContainingIgnoreCaseOrCategoryContainingIgnoreCase(search,search);
 }
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Product add(@RequestBody Product p){
  if(p.getName()==null||p.getName().isBlank()) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Product name required");
  if(p.getPrice()==null||p.getPrice().signum()<0) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Valid price required");
  p.setId(null); return repo.save(p);
 }
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){
  if(!repo.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Product not found");
  repo.deleteById(id);
 }
}
