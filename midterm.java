void main () {
    int totalItems = Integer.parseInt(IO.readln("Enter total items : "));
    int itemsPerBox = Integer.parseInt(IO.readln("Enter items per box : "));
    double boxCost = Double.parseDouble(IO.readln("Enter box cost : "));
    double shippingPerBox = Double.parseDouble(IO.readln("Enter shipping per box : "));
    int fullBoxes = totalItems/itemsPerBox;
    int remainingItems = totalItems%itemsPerBox;
    if (remainingItems!=0) {
        int totalBoxes = fullBoxes+1;
        IO.println("Full boxes = "+fullBoxes);
        IO.println("Remaining items = "+remainingItems);
        IO.println("Total boxes = "+totalBoxes);

    double packagingCost = totalBoxes*boxCost;
    double shippingCost = totalBoxes*shippingPerBox;
    double totalCost = packagingCost+shippingCost;
        IO.println("Packaging cost = "+totalBoxes+" * "+boxCost+" = "+packagingCost);
        IO.println("Shipping cost = "+totalBoxes+" * "+shippingPerBox+" = "+shippingCost);
        IO.println("Total cost = "+totalCost);
        IO.println("---Need extra box ---");
    }
    else { int totalBoxes = fullBoxes;
        IO.println("Full boxes = "+fullBoxes);
        IO.println("Remaining items = "+remainingItems);
        IO.println("Total boxes = "+totalBoxes);

    double packagingCost = totalBoxes*boxCost;
    double shippingCost = totalBoxes*shippingPerBox;
    double totalCost = packagingCost+shippingCost;
        IO.println("Packaging cost = "+totalBoxes+" * "+boxCost+" = "+packagingCost);
        IO.println("Shipping cost = "+totalBoxes+" * "+shippingPerBox+" = "+shippingCost);
        IO.println("Total cost = "+totalCost);
        IO.println("--- No extra box needed ---");
    }
}