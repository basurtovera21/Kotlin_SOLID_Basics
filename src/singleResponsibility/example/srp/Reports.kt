package singleResponsibility.example.srp

class Reports {
    fun generateReport(employee: Employee) {
        println("Generando reporte de: ${employee.role} ${employee.name}")
    }
}
