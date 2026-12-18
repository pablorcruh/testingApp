package ec.com.pablorcruh.testingapp.productlist.presentation

import ec.com.pablorcruh.testingapp.productlist.domain.model.Product
import ec.com.pablorcruh.testingapp.productlist.domain.model.SortOption

sealed class ProductListUIState {
    data object Loading: ProductListUIState()
    data class Error(val message: String): ProductListUIState()
    data class Success(
        val products:List<Product>,
        val categories: List<String>,
        val selectedCategory: String?,
        val sortOption: SortOption
    ): ProductListUIState()
}