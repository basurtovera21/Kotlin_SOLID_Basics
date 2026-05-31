package dependencyInversion.example.nodip

class RepositorySQLNoDIP {
    fun save(data: String) {
        println("Guardando en SQL: $data")
    }
}