package com.example.listaludzi;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import java.util.List;

@RestController
@RequestMapping("/api")
public class RestPersonController{
    final PersonService ps;

    public RestPersonController(PersonService ps){
        this.ps=ps;
    }

    @GetMapping("/people")
    public List<Person> getPeople(){
        return ps.getPeople();
    }
    
    @GetMapping("/people/{index}")
    public ResponseEntity<Person> getPerson(@PathVariable int index){
        try{
            return ResponseEntity.ok(ps.getPerson(index));
        } catch(Exception e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @PostMapping("/people")
    public ResponseEntity<?> addPerson(@RequestBody Person p){
        ps.addPerson(p);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PutMapping("/people/{index}")
    public ResponseEntity<?> updatePerson(@PathVariable int index, @RequestBody Person p){
        try{
            ps.getPeople().set(index, p);
            return ResponseEntity.ok().build();
        } catch(Exception e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @DeleteMapping("/people/{index}")
    public ResponseEntity<String> deletePerson(@PathVariable int index){
        try{
            ps.removePerson(index);
            return ResponseEntity.ok().build();
        } catch(Exception e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
}