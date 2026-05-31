package openClosed.practice.ocp

class PayPalPayment : PaymentMethod {
    override fun pay(amount: Double) {
        println("Pagando con PayPal: $$amount")
    }
}