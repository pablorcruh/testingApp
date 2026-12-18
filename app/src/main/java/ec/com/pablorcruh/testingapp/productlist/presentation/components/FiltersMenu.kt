package ec.com.pablorcruh.testingapp.productlist.presentation.components

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import ec.com.pablorcruh.testingapp.productlist.domain.model.SortOption
import ec.com.pablorcruh.testingapp.productlist.presentation.ProductListUIState

@Composable
fun FiltersMenu(
    modifier: Modifier = Modifier,
    state: ProductListUIState.Success,
    onCategorySelected: (String?) -> Unit,
    onSortSelected: (SortOption) -> Unit
){
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column (modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)){
            Text(text ="Categorias")
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(state = rememberScrollState())
            ) {
                state.categories.forEach {category ->
                    FilterChip(
                        selected = state.selectedCategory == null ,
                        onClick = {
                            onCategorySelected(null)
                        },
                        label = {Text("Todas", style = MaterialTheme.typography.labelSmall)}
                    )
                    FilterChip(
                        selected = category.equals(state.selectedCategory, ignoreCase = true),
                        onClick = {
                            onCategorySelected(category)
                        },
                        label = {Text(category, style = MaterialTheme.typography.labelSmall)}
                    )
                }
            }
            HorizontalDivider()
            Text("Ordenar por")
            Row(
                Modifier
                    .fillMaxWidth()
            ){
                FilterChip(
                    modifier = Modifier.weight(1f),
                    selected = state.sortOption == SortOption.PRICE_ASC,
                    onClick = {
                        onSortSelected(SortOption.PRICE_ASC)
                    },
                    label = {
                        Text("Precio Arriba", style = MaterialTheme.typography.labelSmall)
                    }
                )

                FilterChip(
                    modifier = Modifier.weight(1f),
                    selected = state.sortOption == SortOption.PRICE_DESC,
                    onClick = {
                        onSortSelected(SortOption.PRICE_DESC)
                    },
                    label = {
                        Text("Precio Abajo", style = MaterialTheme.typography.labelSmall)
                    }
                )

                FilterChip(
                    modifier = Modifier.weight(1f),
                    selected = state.sortOption == SortOption.DISCOUNT,
                    onClick = {
                        onSortSelected(SortOption.NONE)
                    },
                    label = {
                        Text("Descuento", style = MaterialTheme.typography.labelSmall)
                    }
                )
            }
        }
    }
}