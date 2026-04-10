package fr.epf.sni1.gc

import fr.epf.sni1.gc.model.Client
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface ClientService {

    @GET("api")
    suspend fun getClients( @Query("results") size : Int = 20) : GetClientsResponse

}

data class GetClientsResponse(val results: List<User>)
data class User(val gender: String, val name: Name, val picture: Picture)
data class Name(val last: String, val first: String)
data class Picture(val thumbnail: String)