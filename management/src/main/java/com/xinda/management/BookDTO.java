package com.xinda.management;

public record BookDTO(Long id,
                      String title,
                      String author,
                      String name,
                      String isbn,
                      String reader) {
}
