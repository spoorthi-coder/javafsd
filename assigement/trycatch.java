class Main {
    public static void main(String args[]) {

        try {
            boolean bankServerAvailable = false;
            double paymentAmount = 5000;

            if (!bankServerAvailable) {
                throw new Exception("Bank Server is currently unavailable.");
            }

            System.out.println("Payment of ₹" + paymentAmount + " Successful.");
        }

        catch (Exception e) {
            System.out.println("Payment Failed!");
            System.out.println(e.getMessage());
            System.out.println("Please try again later.");
        }

        System.out.println("Thank you for using our Online Payment System.");
    }
}