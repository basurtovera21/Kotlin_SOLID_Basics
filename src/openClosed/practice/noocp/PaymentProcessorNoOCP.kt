package openClosed.practice.noocp

class PaymentProcessorNoOCP {
    var cardPaymentNoOCP: CardPaymentNoOCP? = null

    fun pay(amount: Double) {
        cardPaymentNoOCP?.pay(amount)
    }
}