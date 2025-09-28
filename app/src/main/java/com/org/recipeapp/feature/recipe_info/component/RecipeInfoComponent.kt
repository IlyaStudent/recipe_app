package com.org.recipeapp.feature.recipe_info.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.org.domain.entity.RecipeInfoEntity
import com.org.recipeapp.R
import com.org.recipeapp.core.ui.component.cached_network_image.CachedNetworkImage

@Composable
fun RecipeInfoComponent(
    recipe: RecipeInfoEntity,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .verticalScroll(rememberScrollState())
    ) {
        RecipeInfoHeader(recipe = recipe)

        Spacer(modifier = Modifier.height(16.dp))

        Column(
            modifier = Modifier.padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            DietTagsCard(recipe = recipe)

            DishTypesCard(dishTypes = recipe.dishTypes)

            if (recipe.summary.isNotEmpty()) {
                SummaryCard(summary = recipe.summary)
            }

            if (recipe.instructions.isNotEmpty()) {
                InstructionsCard(instructions = recipe.instructions)
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@Composable
fun RecipeInfoHeader(
    recipe: RecipeInfoEntity,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(300.dp)
    ) {
        CachedNetworkImage(
            imageUrl = recipe.image,
            modifier = Modifier.fillMaxSize(),
            contentDescription = recipe.title
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color.Transparent,
                            Color.Black.copy(alpha = 0.6f)
                        ),
                        startY = 300f
                    )
                )
        )

        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = recipe.title,
                style = MaterialTheme.typography.headlineLarge,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            RecipeMetaInfo(
                readyInMinutes = recipe.readyInMinutes,
                servings = recipe.servings,
                aggregateLikes = recipe.aggregateLikes,
                healthScore = recipe.healthScore,
                pricePerServing = recipe.pricePerServing
            )
        }

        RecipeScoreBadge(
            score = recipe.spoonacularScore.toInt(),
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(16.dp)
        )
    }
}

@Composable
fun RecipeMetaInfo(
    readyInMinutes: Int,
    servings: Int,
    aggregateLikes: Int,
    healthScore: Double,
    pricePerServing: Double,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        RecipeMetaItem(
            icon = Icons.Default.Check,
            value = stringResource(R.string.number_min, readyInMinutes),
            color = Color.White
        )

        RecipeMetaItem(
            icon = Icons.Default.AccountCircle,
            value = stringResource(R.string.number_servings, servings),
            color = Color.White
        )

        RecipeMetaItem(
            icon = Icons.Default.Favorite,
            value = aggregateLikes.toString(),
            color = Color.White
        )

        RecipeMetaItem(
            icon = Icons.Default.Favorite,
            value = healthScore.toString(),
            color = Color.White
        )

        RecipeMetaItem(
            icon = Icons.Default.ShoppingCart,
            value = "%.2f".format(pricePerServing / 100),
            color = Color.White
        )
    }
}

@Composable
fun RecipeMetaItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    value: String,
    color: Color,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            modifier = Modifier.size(16.dp),
            tint = color
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(
            text = value,
            color = color,
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
fun RecipeScoreBadge(
    score: Int,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(8.dp),
        colors = CardDefaults.cardColors(
            containerColor = when {
                score >= 80 -> Color(0xFF4CAF50)
                score >= 60 -> Color(0xFF2196F3)
                else -> Color(0xFFFF9800)
            }
        )
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.Star,
                contentDescription = stringResource(R.string.score),
                modifier = Modifier.size(16.dp),
                tint = Color.White
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = score.toString(),
                color = Color.White,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun DietTagsCard(
    recipe: RecipeInfoEntity,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = stringResource(R.string.dietary_features),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            val dietTags = mutableListOf<String>()
            if (recipe.vegetarian) dietTags.add(stringResource(R.string.vegetarian))
            if (recipe.vegan) dietTags.add(stringResource(R.string.vegan))
            if (recipe.glutenFree) dietTags.add(stringResource(R.string.gluten_free))
            if (recipe.dairyFree) dietTags.add(stringResource(R.string.dairy_free))
            if (recipe.veryHealthy) dietTags.add(stringResource(R.string.very_healthy))
            if (recipe.cheap) dietTags.add(stringResource(R.string.cheap))
            if (recipe.sustainable) dietTags.add(stringResource(R.string.sustainable))

            if (dietTags.isNotEmpty()) {
                DietTagsFlowRow(tags = dietTags)
            } else {
                Text(
                    text = stringResource(R.string.no_special_features),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
fun DietTagsFlowRow(
    tags: List<String>,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        tags.forEach { tag ->
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.1f))
                    .padding(horizontal = 12.dp, vertical = 6.dp)
            ) {
                Text(
                    text = tag,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}

@Composable
fun SummaryCard(
    summary: String,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = stringResource(R.string.description),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = summary.replace(Regex("<.*?>"), ""),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
fun InstructionsCard(
    instructions: String,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = stringResource(R.string.cooking_instructions),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            if (instructions.isNotEmpty()) {
                Text(
                    text = instructions.replace(Regex("<.*?>"), ""),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            } else {
                Text(
                    text = stringResource(R.string.no_instructions),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
fun DishTypesCard(
    dishTypes: List<String>,
    modifier: Modifier = Modifier,
) {
    if (dishTypes.isNotEmpty()) {
        Card(
            modifier = modifier,
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = stringResource(R.string.types_of_dishes),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )

                DishTypesFlowRow(dishTypes = dishTypes)
            }
        }
    }
}

@Composable
fun DishTypesFlowRow(
    dishTypes: List<String>,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        dishTypes.take(5).forEach { dishType ->
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .background(MaterialTheme.colorScheme.secondary.copy(alpha = 0.1f))
                    .padding(horizontal = 12.dp, vertical = 6.dp)
            ) {
                Text(
                    text = dishType,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.secondary,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}