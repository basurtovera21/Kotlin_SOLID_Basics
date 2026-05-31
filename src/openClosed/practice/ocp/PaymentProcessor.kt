package openClosed.practice.ocp

class PaymentProcessor {
    var paymentMethod: PaymentMethod? = null

    fun pay(amount: Double) {
        paymentMethod?.pay(amount)
    }
}