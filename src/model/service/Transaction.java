package model.service;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Transaction {
    
    public enum Type{
        DEPOSIT, WITHDRAWAL, TRANSFER_IN, TRANSFER_OUT
    }

    private Type type;
    private BigDecimal amount;
    private LocalDateTime timestamp;
    private String details; //for source or target account for transfer

    // constructor for thhe class TRANSATION
    public Transaction(Type type, BigDecimal amount, String details){
        this.type = type;
        this.amount = amount;
        this.details = details;
        this.timestamp = LocalDateTime.now();
    }

    //getters
    public Type getType(){
        return type;
    }
    public BigDecimal getAmount(){
        return amount;
    }
    public String getDetails(){
        return details;
    }
    public LocalDateTime geTimestamp(){
        return timestamp;
    }
    @Override
    public String toString(){
        return timestamp + "|" + type + "|" + amount + "|" + details;
    }

    }

