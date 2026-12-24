package lesco.model;

public interface Billable{
       double calculateEnergyCost();
       double calculateSurcharge();
       double calculateTotalBill();
}