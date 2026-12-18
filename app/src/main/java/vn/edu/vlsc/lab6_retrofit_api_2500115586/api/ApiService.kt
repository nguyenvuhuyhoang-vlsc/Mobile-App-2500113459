package vn.edu.vlsc.lab6_retrofit_api_2500115586.api

import retrofit2.http.GET
import retrofit2.http.Path
import vn.edu.vlsc.lab6_retrofit_api_2500115586.model.Product

interface ApiService {
    @GET("products")
    suspend fun getProducts(): List<Product>

    @GET("products/{id}")
    suspend fun getProductById(@Path("id") id: Int): Product
}