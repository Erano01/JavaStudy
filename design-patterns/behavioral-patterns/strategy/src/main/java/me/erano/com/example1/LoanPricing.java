package me.erano.com.example1;

//Abstract Strategy
public interface LoanPricing {
    double calculateInterestRate(LoanApplicationModel applicationModel);
}
