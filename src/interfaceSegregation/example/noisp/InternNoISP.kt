package interfaceSegregation.example.noisp

class InternNoISP : TasksNoISP {
    override fun generateReport() {
        println("Generando reporte del becario")
    }
    override fun calculatePayment() {
        println("No hay pago")
    }
}