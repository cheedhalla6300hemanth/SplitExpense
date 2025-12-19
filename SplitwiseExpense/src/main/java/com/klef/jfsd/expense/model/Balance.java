package com.klef.jfsd.expense.model;

import jakarta.persistence.*;

@Entity
@Table(name="balance_table")
public class Balance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long fromUser;
    private Long toUser;
    private Double amount;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getFromUser() { return fromUser; }
    public void setFromUser(Long fromUser) { this.fromUser = fromUser; }

    public Long getToUser() { return toUser; }
    public void setToUser(Long toUser) { this.toUser = toUser; }

    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }
}
