
package com.example.demo;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
public class BookRestController {

    private final BookRepository bookRepository;

    public BookRestController(BookRepository bookRepository){
        this.bookRepository =bookRepository;
    }


    //GET -> Lecture
    //POST ->Creation (Persistence DB)
    //PUT -> UPDATE (Persistence DB)
    //DELETE -> Suppression (Persistence DB)

    @GetMapping("/book")
    public String get(@RequestParam String bookName, @RequestParam Integer bookPages) {

        log.info(bookName);
        log.info(String.valueOf(bookPages));

        BookEntity existingbook = bookRepository.findByNameAndPages(bookName,bookPages );

        if(existingbook==null){

            BookEntity newBook = BookEntity.builder()
                    .name(bookName)
                    .pages(bookPages)
                    .build();

            bookRepository.save(newBook);

            return "le livre a ete bien creer";

        }else{

             return "le livre existe deja";
        }
    }
}