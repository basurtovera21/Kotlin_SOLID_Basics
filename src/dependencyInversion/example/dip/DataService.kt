package dependencyInversion.example.dip

class DataService(private val repository: Repository) {
    fun saveData(data: String) {
        repository.save(data)
    }
}