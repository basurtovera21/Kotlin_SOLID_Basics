package dependencyInversion.example.nodip

class DataServiceNoDIP(private val repository: RepositorySQLNoDIP) {
    fun saveData(data: String) {
        repository.save(data)
    }
}