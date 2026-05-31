package interfaceSegregation.example.noisp

class EmployeeNoISP : TasksNoISP {
    override fun generateReport() {
        println("Generando reporte del empleado")
    }

    override fun calculatePayment() {
        println("Calculando pago del empleado")
    }
}