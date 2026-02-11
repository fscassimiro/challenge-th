import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class PaymentProcessor {



    private List<Payment> payments = new ArrayList<>();

    PaymentProcessor(){

    }

    public PaymentProcessor(List<Payment> payments) {
    }

    public List<Payment> getPaymentByStatus(StatusEnum status){
        List<Payment> paymentsCopy = new ArrayList<>();

        for(Payment p: payments){
            if(p.getStatus() == status){
                paymentsCopy.add(p);
            }
        }

        return paymentsCopy;
    }

    public double getAverageOfSuccessfulPayments(){
        return getAmountOfSuccessfulPayments() / getNumberOfSuccessfulPayments();
    }

    public double getAmountOfSuccessfulPayments(){

        double amountSum = 0L;

        for(Payment p: getPayments()){
            if(p.getStatus() == StatusEnum.SUCCESS){
                amountSum += p.getAmount();
            }
        }

        return amountSum;

    }

    public int getNumberOfSuccessfulPayments(){
        int count = 0;

        for(Payment p: getPayments()){
            if(p.getStatus() == StatusEnum.SUCCESS){
                count += 1;
            }
        }

        return count;
    }

    public int getNumberOfPayments(){
        return payments.size();
    }

    public void addPayment(Payment payment){
        payments.add(payment);
    }

    public List<Payment> getPayments() {
        return payments;
    }

    public void setPayments(List<Payment> payments) {
        this.payments = payments;
    }

}
