package Z_Learning.bookStore.Model.User;

import Z_Learning.bookStore.Model.Book;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Admin extends User {
    Book book;
    //stocks full
    public Admin(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;

    }

}
