package romero.jonathan.practicaautenticacionromeroj.domain


import romero.jonathan.practicaautenticacionromeroj.data.Repository

class CanAccessToApp {

    val repository = Repository()

    suspend operator fun invoke(): Boolean {
        val currentVersion = repository.getCurrentVersion() //1.0.3
        val minAllowedVersion = repository.getMinAllowedVersion() //1.0.2

        for (index in 0 until maxOf(currentVersion.size, minAllowedVersion.size)) {
            val currentPart = currentVersion.getOrElse(index) { 0 }
            val minVersionPart = minAllowedVersion.getOrElse(index) { 0 }
            if(currentPart!=minVersionPart){
                return currentPart > minVersionPart
            }
        }

        return true
    }
}