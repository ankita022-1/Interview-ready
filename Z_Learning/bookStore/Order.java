package Z_Learning.bookStore;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Order {
    String OrderID;
    Payment payment;
}
