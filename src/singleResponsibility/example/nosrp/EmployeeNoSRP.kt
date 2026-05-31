package singleResponsibility.example.nosrp

class EmployeeNoSRP (var name: String, var role: String) {
    fun generateReport() {
        println("Generando reporte de: $role $name")
    }
}