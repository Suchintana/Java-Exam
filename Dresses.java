void main() {
    int pricePerOne = Integer.parseInt(IO.readln("Enter price of one dress: "));
    int dresses = Integer.parseInt(IO.readln("Enter number of dresses to buy: "));
    int discountRate = Integer.parseInt(IO.readln("Enter discount rate: "));
    double totalCost = pricePerOne*dresses;
    double discountAmount = totalCost*discountRate/100;
    double netPay = totalCost-discountAmount;
    IO.println("Total cost = "+totalCost+" Baht");
    IO.println("discountAmount = "+discountAmount+" Baht");
    IO.println("Net pay : "+netPay+" Baht");
    
}