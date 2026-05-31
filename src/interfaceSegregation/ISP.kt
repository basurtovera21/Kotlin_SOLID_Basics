package interfaceSegregation

import interfaceSegregation.example.isp.Employee
import interfaceSegregation.example.isp.Intern
import interfaceSegregation.example.noisp.EmployeeNoISP
import interfaceSegregation.example.noisp.InternNoISP
import interfaceSegregation.practice.isp.SmartTelevision
import interfaceSegregation.practice.isp.Television
import interfaceSegregation.practice.noisp.TelevisionNoISP
import utils.msg

private fun main() {
    msg("Sin ISP")
    val employeeNoISP = EmployeeNoISP()
    employeeNoISP.generateReport()
    employeeNoISP.calculatePayment()

    val internNoISP = InternNoISP()
    internNoISP.generateReport()
    internNoISP.calculatePayment()

    msg("Con ISP")
    val employee = Employee()
    employee.generateReport()
    employee.calculatePayment()

    val intern = Intern()
    intern.generateReport()

    msg("Tarea ISP")
    msg("Sin ISP")
    val tvNoISP = TelevisionNoISP()
    tvNoISP.volumeDown()
    tvNoISP.volumeUp()
    tvNoISP.showApps()

    msg("Con ISP")
    val tv = Television()
    tv.volumeDown()
    tv.volumeUp()

    val smartTv = SmartTelevision()
    smartTv.volumeDown()
    smartTv.volumeUp()
    smartTv.showApps()
}