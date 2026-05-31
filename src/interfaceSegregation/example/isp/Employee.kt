package interfaceSegregation.example.isp

class Employee : Reports, Payment {
    override fun generateReport() {
        println("Generando reporte del empleado")
    }

    override fun calculatePayment() {
        println("Calculando pago del empleado")
    }
}