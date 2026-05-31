package openClosed

import openClosed.example.noocp.NotificationServiceNoOCP
import openClosed.example.noocp.NotifierEmailNoOCP
import openClosed.example.noocp.NotifierSMSNoOCP
import openClosed.example.ocp.NotificationService
import openClosed.example.ocp.Notifier
import openClosed.example.ocp.NotifierEmail
import openClosed.example.ocp.NotifierSMS
import openClosed.practice.noocp.CardPaymentNoOCP
import openClosed.practice.noocp.PaymentProcessorNoOCP
import openClosed.practice.ocp.CardPayment
import openClosed.practice.ocp.PayPalPayment
import openClosed.practice.ocp.PaymentProcessor
import utils.msg

private fun main() {
    msg("Sin OCP")
    val notifierEmailNoOCP = NotifierEmailNoOCP()
    val notificationServiceNoOCP = NotificationServiceNoOCP()
    notificationServiceNoOCP.notifierEmail = notifierEmailNoOCP
    notificationServiceNoOCP.send("Oferta!")
    val notifierSMSNoOCP = NotifierSMSNoOCP()
    notificationServiceNoOCP.notifierSMS = notifierSMSNoOCP
    notificationServiceNoOCP.send("Código de verificación")

    msg("Con OCP")
    val notifierEmail: NotifierEmail = NotifierEmail()
    val notificationService = NotificationService()
    notificationService.notifier = notifierEmail
    notificationService.send("Oferta!")

    val notifierSMS: Notifier = NotifierSMS()
    notificationService.notifier = notifierSMS
    notificationService.send("Código de verificación")

    msg("Tarea OCP")
    msg("Sin OCP")
    val cardPaymentNoOCP = CardPaymentNoOCP()
    val paymentProcessorNoOCP = PaymentProcessorNoOCP()
    paymentProcessorNoOCP.cardPaymentNoOCP = cardPaymentNoOCP
    paymentProcessorNoOCP.pay(59.99)

    msg("Con OCP")
    val cardPayment = CardPayment()
    val paymentProcessor = PaymentProcessor()
    paymentProcessor.paymentMethod = cardPayment
    paymentProcessor.pay(59.99)

    val payPalPayment = PayPalPayment()
    paymentProcessor.paymentMethod = payPalPayment
    paymentProcessor.pay(25.0)
}