package vn.edu.vlsc.lab6.repository

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import vn.edu.vlsc.lab6.model.Product
import vn.edu.vlsc.lab6.model.RetrofitClient

class ProductRepository {
    suspend fun fetchProducts(): List<Product> {
        return withContext(Dispatchers.IO) {
            RetrofitClient.instance.getProducts()
        }
    }

    suspend fun fetchProductDetail(productId: Int): Product {
        return withContext(Dispatchers.IO) {
            RetrofitClient.instance.getProductDetail(productId)
        }
    }
}