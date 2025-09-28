package com.org.recipeapp.feature.recipe_list.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.org.recipeapp.core.util.MealType

@Composable
fun MealTypeFilterComponent(
    modifier: Modifier = Modifier,
    selectedMealType: MealType?,
    onMealTypeSelected: (MealType) -> Unit,
) {
    LazyRow(
        modifier = modifier
            .padding(vertical = 16.dp)
            .clipToBounds(),
        contentPadding = PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(items = MealType.entries) { mealType ->
            FilterChip(
                selected = selectedMealType == mealType,
                onClick = {
                    onMealTypeSelected(
                        mealType
                    )
                },
                label = { Text(stringResource(mealType.labelResId)) },
                leadingIcon = {
                    Icon(
                        imageVector = mealType.icon,
                        contentDescription = stringResource(mealType.labelResId)
                    )
                },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                    selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    }

}