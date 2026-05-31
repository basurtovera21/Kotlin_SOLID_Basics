package dependencyInversion

import dependencyInversion.example.dip.DataService
import dependencyInversion.example.dip.RepositoryFirebase
import dependencyInversion.example.dip.Repository
import dependencyInversion.example.dip.RepositorySQL
import dependencyInversion.example.nodip.DataServiceNoDIP
import dependencyInversion.example.nodip.RepositoryFirebaseNoDIP
import dependencyInversion.example.nodip.RepositorySQLNoDIP
import dependencyInversion.practice.dip.MessengerSMS
import dependencyInversion.practice.dip.MessengerService
import dependencyInversion.practice.dip.MessengerWA
import dependencyInversion.practice.nodip.MessengerSMSNoDIP
import dependencyInversion.practice.nodip.MessengerServiceNoDIP
import dependencyInversion.practice.nodip.MessengerWANoDIP
import utils.msg

private fun main() {
    msg("Sin DIP")
    val repositorySQLNoDIP = RepositorySQLNoDIP()
    val repositoryFirebaseNoDIP = RepositoryFirebaseNoDIP()
    //val dataServiceNoDIP = DataServiceNoDIP(repositoryFirebaseNoDIP)
    val dataServiceNoDIP = DataServiceNoDIP(repositorySQLNoDIP)
    dataServiceNoDIP.saveData("Insertar tabla...")

    msg("Con DIP")
    var repository: Repository = RepositorySQL()
    val dataServiceSQL = DataService(repository)
    dataServiceSQL.saveData("Insertar tabla...")

    repository = RepositoryFirebase()
    val dataServiceFirebase = DataService(repository)
    dataServiceFirebase.saveData("Insertar JSON...")

    msg("Tarea DIP")
    msg("Sin DIP")
    val messengerSMSNoDIP = MessengerSMSNoDIP()
    val messengerWANoDIP = MessengerWANoDIP()
    //val messengerServiceNoDIP = MessengerServiceNoDIP(messengerWANoDIP)
    val messengerServiceNoDIP = MessengerServiceNoDIP(messengerSMSNoDIP)
    messengerServiceNoDIP.send("Estimado cliente...")

    msg("Con DIP")
    val messengerSMS = MessengerSMS()
    val messengerServiceSMS = MessengerService(messengerSMS)
    messengerServiceSMS.send("Estimado cliente...")

    val messengerWA = MessengerWA()
    val messengerServiceWA = MessengerService(messengerWA)
    messengerServiceWA.send("Comunicado...")
}