package io.java.practice;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class TransactionsDto {
    private int userId;
    private int transactionId;
}
