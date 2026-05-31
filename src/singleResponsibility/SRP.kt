package singleResponsibility

import singleResponsibility.example.nosrp.EmployeeNoSRP
import singleResponsibility.example.srp.Employee
import singleResponsibility.example.srp.Reports
import singleResponsibility.practice.nosrp.UserNoSRP
import singleResponsibility.practice.srp.UserService
import utils.msg

private fun main() {
    msg("Sin SRP")
    val employeeNoSRP = EmployeeNoSRP("Carlos", "Programador")
    employeeNoSRP.generateReport()

    msg("Con SRP")
    val employee : Employee = Employee("George", "Contador")
    val reports = Reports()
    reports.generateReport(employee)

    msg("Tarea SRP")
    msg("Sin SRP")
    val userNoSRP = UserNoSRP()
    userNoSRP.createUser("María", "mariagmail.com")

    msg("Con SRP")
    val userService = UserService()
    userService.createUser("María", "mariagmail.com")
}


