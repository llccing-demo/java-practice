package com.xinda.booklist;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class BookController {

    private static final Logger log = LoggerFactory.getLogger(BookController.class);

    private final RecommandInfo recommandInfo;
    private BookRepository bookRepository;

    public BookController(RecommandInfo recommandInfo, BookRepository bookRepository) {
        this.recommandInfo = recommandInfo;
        this.bookRepository = bookRepository;
    }

    @PostMapping("/reader")
    public String addBook(@RequestParam("name") String name) {
        Book book = new Book();
        book.setName(name);
        bookRepository.save(book);
        log.info("Saved book name={}, total={}", name, bookRepository.count());
        return "redirect:/";
    }

    @GetMapping("/")
    public String getBooks(Model model) {
        List<Book> books = bookRepository.findAll();
        log.debug("Listing {} books", books.size());
        model.addAttribute("recommandId", recommandInfo.getId());
        model.addAttribute("books", books);
        return "reader";
    }

    @PostMapping("/delete")
    public String deleteBook(@RequestParam("id") Long id) {
        log.info("Deleting book id={}", id);
        bookRepository.deleteById(id);
        return "redirect:/";
    }
}
