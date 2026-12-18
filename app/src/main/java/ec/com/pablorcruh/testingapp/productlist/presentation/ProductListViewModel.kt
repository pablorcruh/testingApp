package ec.com.pablorcruh.testingapp.productlist.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import ec.com.pablorcruh.testingapp.productlist.domain.model.SortOption
import ec.com.pablorcruh.testingapp.productlist.domain.usecases.GetProductUseCase
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProductListViewModel @Inject constructor(
    private val getProductUseCase: GetProductUseCase
): ViewModel(){

    private val _uiState = MutableStateFlow<ProductListUIState>(ProductListUIState.Loading)
    val uiState : StateFlow<ProductListUIState> = _uiState.asStateFlow()

    private val _events = MutableSharedFlow<ProductListEvent>(extraBufferCapacity = 1)
    val events: SharedFlow<ProductListEvent> = _events

    init{
        loadProducts()
    }

    fun loadProducts(){
        _uiState.value = ProductListUIState.Loading
        getProductUseCase()
            .onEach { products ->
                val categories = products.map { it.category }.distinct().sorted()
                _uiState.value = ProductListUIState.Success(
                    products = products,
                    categories = categories,
                    selectedCategory = null,
                    sortOption = SortOption.DISCOUNT
                    )
            }
            .catch { e->
                _uiState.value = ProductListUIState.Error(e.message.orEmpty())
            }
            .launchIn(viewModelScope)

    }

    fun setCategory(category: String?){
        viewModelScope.launch {

        }
    }

    fun setSortOption(sortOption: SortOption){

    }
}