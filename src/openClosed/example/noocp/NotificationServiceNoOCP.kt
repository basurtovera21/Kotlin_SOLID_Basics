package openClosed.example.noocp

class NotificationServiceNoOCP {
    var notifierEmail: NotifierEmailNoOCP? = null
    var notifierSMS: NotifierSMSNoOCP? = null

    fun send(message: String) {
        notifierEmail?.send(message)
    }

    fun sendSMS(message: String) {
        notifierSMS?.send(message)
    }
}