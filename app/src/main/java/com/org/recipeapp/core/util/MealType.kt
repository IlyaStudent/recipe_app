package com.org.recipeapp.core.util

import androidx.compose.ui.graphics.vector.ImageVector
import com.org.recipeapp.R
import com.org.recipeapp.core.ui.component.custom_icons.CustomIcons

enum class MealType(
    val labelResId: Int,
    val value: String,
    val icon: ImageVector,
) {
    MAIN_COURSE(
        labelResId = R.string.main_course,
        value = "main course",
        icon = CustomIcons.Utensils
    ),
    SIDE_DISH(
        labelResId = R.string.side_dish,
        value = "side dish",
        icon = CustomIcons.Bean
    ),
    DESSERT(
        labelResId = R.string.dessert,
        value = "dessert",
        icon = CustomIcons.Dessert
    ),
    APPETIZER(
        labelResId = R.string.appetizer,
        value = "appetizer",
        icon = CustomIcons.Grape
    ),
    SALAD(
        labelResId = R.string.salad,
        value = "salad",
        icon = CustomIcons.Salad
    ),
    BREAD(
        labelResId = R.string.bread,
        value = "bread",
        icon = CustomIcons.Wheat
    ),
    BREAKFAST(
        labelResId = R.string.breakfast,
        value = "breakfast",
        icon = CustomIcons.EggFried
    ),
    SOUP(
        labelResId = R.string.soup,
        value = "soup",
        icon = CustomIcons.Soup
    ),
    BEVERAGE(
        labelResId = R.string.beverage,
        value = "beverage",
        icon = CustomIcons.Coffee
    ),
    SAUCE(
        labelResId = R.string.sauce,
        value = "sauce",
        icon = CustomIcons.CookingPot
    ),
    MARINADE(
        labelResId = R.string.marinade,
        value = "marinade",
        icon = CustomIcons.ChefHat
    ),
    FINGER_FOOD(
        labelResId = R.string.finger_food,
        value = "fingerfood",
        icon = CustomIcons.Sandwich
    ),
    SNACK(
        labelResId = R.string.snack,
        value = "snack",
        icon = CustomIcons.Pizza
    ),
    DRINK(
        labelResId = R.string.drink,
        value = "drink",
        icon = CustomIcons.GlassWater
    );
}