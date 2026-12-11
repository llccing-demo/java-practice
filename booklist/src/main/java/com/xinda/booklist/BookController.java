package com.xinda.booklist;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class BookController {

    @Autowired
    private BookRepository bookRepository;

    @PostMapping("/reader")
    public String addBook(@RequestParam("name") String name) {
        Book book = new Book();
        book.setName(name);
        bookRepository.save(book);
        System.out.println(bookRepository.findAll().stream().count());
        return "redirect:/";
    }

    @GetMapping("/")
    public String getBooks(Model model) {
        List<Book> books = bookRepository.findAll();

        model.addAttribute("books", books);
        return "reader";
    }

    @PostMapping("/delete")
    public String deleteBook(@RequestParam("id") Long id) {
        bookRepository.deleteById(id);
        return "redirect:/";
    }
}
