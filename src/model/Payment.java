package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.atomic.AtomicInteger;


public class Payment {


    public enum PaymentStatus {
        PENDING,
        COMPLETED,
        FAILED
    }


    private static final AtomicInteger ID_COUNTER = new AtomicInteger(1);

    private final int paymentId;
    private final ParkingTicket ticket;
    private final double amount;
    private final LocalDateTime paymentTime;
    private PaymentStatus status;


    public Payment(ParkingTicket ticket, double amount) {
        this.paymentId   = ID_COUNTER.getAndIncrement();
        this.ticket      = ticket;
        this.amount      = amount;
        this.paymentTime = LocalDateTime.now();
        this.status      = PaymentStatus.PENDING;
    }


    public void markCompleted() {
        this.status = PaymentStatus.COMPLETED;
    }

    public void markFailed() {
        this.status = PaymentStatus.FAILED;
    }



    public int getPaymentId()              {
        return paymentId;
    }

    public ParkingTicket getTicket()       {
        return ticket;
    }

    public double getAmount()              {
        return amount;
    }

    public LocalDateTime getPaymentTime()  {
        return paymentTime;
    }

    public PaymentStatus getStatus()       {
        return status;
    }

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        return "Payment #" + paymentId +
               " | Ticket #" + ticket.getTicketId() +
               " | Rs." + String.format("%.2f", amount) +
               " | Status: " + status +
               " | Time: " + paymentTime.format(fmt);
    }
}
