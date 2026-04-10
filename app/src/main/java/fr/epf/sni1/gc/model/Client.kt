package fr.epf.sni1.gc.model

enum class Gender {
    MAN,WOMAN
}


data class Client(
    val lastName: String,
    val firstName: String,
    val gender: Gender,
    val imageUri : String = "")  {

    companion object  {
        fun generate(nb : Int = 20) = (1..nb).map {
            Client("nom${it}",
                "prenom${it}",
                if(it%3 == 0) Gender.MAN else Gender.WOMAN)
        }
    }
}


fun generateClients(nb : Int = 20) = (1..nb).map {
        Client("nom${it}",
            "prenom${it}",
            if(it%3 == 0) Gender.MAN else Gender.WOMAN)
    }


