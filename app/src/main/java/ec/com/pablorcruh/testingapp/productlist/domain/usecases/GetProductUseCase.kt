package ec.com.pablorcruh.testingapp.productlist.domain.usecases

import ec.com.pablorcruh.testingapp.productlist.domain.model.Product
import ec.com.pablorcruh.testingapp.productlist.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetProductUseCase @Inject constructor(
    private val productRepository: ProductRepository
) {

    operator fun invoke(): Flow<List<Product>> = productRepository.getProducts()
}