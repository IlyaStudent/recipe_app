package com.org.domain.params

data class RecipesQueryParams(
    val searchQuery: String = "",
    val mealType: String = "",
    val offset: Int = 0,
    val number: Int = DEFAULT_PAGE_SIZE,
) {
    companion object {
        val DEFAULT = RecipesQueryParams()

        const val MAX_OFFSET = 900
        const val DEFAULT_PAGE_SIZE = 20
    }
}
