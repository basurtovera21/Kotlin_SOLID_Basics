package liskovSubstitution

import liskovSubstitution.example.lsp.Rectangle
import liskovSubstitution.example.lsp.Square
import liskovSubstitution.example.lsp.alt.Bicycle
import liskovSubstitution.example.lsp.alt.Car
import liskovSubstitution.example.lsp.alt.Transport
import liskovSubstitution.example.nolsp.PentagonNoLSP
import liskovSubstitution.example.nolsp.RectangleNoLSP
import liskovSubstitution.practice.lsp.Notification
import liskovSubstitution.practice.lsp.NotificationEmail
import liskovSubstitution.practice.lsp.NotificationSMS
import liskovSubstitution.practice.nolsp.NotificationEmailNoLSP
import liskovSubstitution.practice.nolsp.NotificationSMSNoLSP
import utils.msg

private fun main() {
    msg("Sin LSP")
    val rectangleNoLSP = RectangleNoLSP()
    rectangleNoLSP.width = 20
    rectangleNoLSP.height = 10
    msg("Área del rectángulo: ${rectangleNoLSP.getArea()}")
    val pentagonNoLSP = PentagonNoLSP()
    pentagonNoLSP.setMeasurement(5)
    msg("Área del pentágono: ${pentagonNoLSP.getArea()}")

    msg("Con LSP")
    var rectangle = Rectangle()
    rectangle.width = 20
    rectangle.height = 10
    msg("Área del rectángulo: ${rectangle.getArea()}")

    rectangle = Square()
    /*rectangle.width = 20
    rectangle.height = 20*/
    rectangle.setMeasurement(20)
    msg("Área del cuadrado: ${rectangle.getArea()}")

    msg("Ejemplo extra de LSP")
    var transport : Transport = Bicycle()
    transport.move()
    transport = Car()
    transport.move()

    msg("Tarea LSP")
    msg("Sin LSP")
    var notificationEmailNoLSP = NotificationEmailNoLSP()
    notificationEmailNoLSP.send("Aviso para el día luenes...")
    //notificationEmailNoLSP = NotificationSMSNoLSP

    msg("Con LSP")
    var notification = Notification()
    notification.send("Aviso general...")
    notification = NotificationEmail()
    notification.send("Aviso para el día lunes...")
    notification = NotificationSMS()
    notification.send("Alerta por SMS...")
}