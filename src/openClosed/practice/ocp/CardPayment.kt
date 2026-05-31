package openClosed.practice.ocp

class CardPayment : PaymentMethod {
    override fun pay(amount: Double) {
        println("Pagando con tarjeta: $$amount")
    }
}