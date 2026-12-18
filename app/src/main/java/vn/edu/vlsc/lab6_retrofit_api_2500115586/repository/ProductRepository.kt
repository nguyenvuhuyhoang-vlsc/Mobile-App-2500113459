package vn.edu.vlsc.lab6_retrofit_api_2500115586.repository

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import vn.edu.vlsc.lab6_retrofit_api_2500115586.api.RetrofitClient
import vn.edu.vlsc.lab6_retrofit_api_2500115586.model.Product

class ProductRepository {
    suspend fun fetchProducts(): List<Product> {
        return withContext(Dispatchers.IO) {
            RetrofitClient.instance.getProducts()
        }
    }

    suspend fun fetchProductById(id: Int): Product {
        return withContext(Dispatchers.IO) {
            RetrofitClient.instance.getProductById(id)
        }
    }
}