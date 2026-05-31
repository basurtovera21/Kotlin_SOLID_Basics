package dependencyInversion.example.dip

class RepositorySQL : Repository {
    override fun save(data: String) {
        println("Guardando en SQL: $data")
    }
}