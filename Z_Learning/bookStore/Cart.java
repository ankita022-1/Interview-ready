package Z_Learning.bookStore;

import LLD.ChatApp.User;
import Z_Learning.bookStore.Model.Book;
import lombok.*;

import java.util.List;
import java.util.Map;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Cart {
    String cartId;
    User user;
    List<Book> books;
    Map<String, Integer> BookCount;
    Order order;

    //add book
    public void addBook(Book book){

    }
}
